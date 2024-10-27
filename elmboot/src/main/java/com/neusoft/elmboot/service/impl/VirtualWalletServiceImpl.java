package com.neusoft.elmboot.service.impl;

import java.math.BigDecimal;

import com.neusoft.elmboot.mapper.BVirtualWalletMapper;
import com.neusoft.elmboot.mapper.OrdersMapper;
import com.neusoft.elmboot.po.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.neusoft.elmboot.constant.TransactionStatus;
import com.neusoft.elmboot.mapper.VirtualWalletMapper;
import com.neusoft.elmboot.mapper.VirtualWalletTransactionMapper;
import com.neusoft.elmboot.service.VirtualWalletService;

import com.neusoft.elmboot.util.CommonUtil;

@Service
public class VirtualWalletServiceImpl implements VirtualWalletService {
	@Autowired
	private VirtualWalletMapper virtualWalletMapper;
	@Autowired
	private VirtualWalletTransactionMapper transactionMapper;
	@Autowired
	private BVirtualWalletMapper bvirtualWalletMapper;

	@Autowired
	private OrdersMapper ordersMapper;

	@Override
	public VirtualWallet getVirtualWalletByUserId(String userId) {
		return virtualWalletMapper.getVirtualWalletByUserId(userId);
	}

	@Override
	public VirtualWallet getVirtualWallet(Integer walletId) {

		return virtualWalletMapper.getVirtualWallet(walletId);
	}

	@Override
	public BigDecimal getBalance(Integer walletId) {

		return virtualWalletMapper.getBalance(walletId);
	}

	//提现
	@Override
	public int debit(Integer walletId, BigDecimal amount) {
		VirtualWallet wallet = virtualWalletMapper.getVirtualWallet(walletId);
        VirtualWalletTransaction transaction = new VirtualWalletTransaction();
		try {
			wallet.debit(amount);
		} catch(InsufficientBalanceException e){
            transaction.setStatus(TransactionStatus.DEBIT_FAILED);
			e.printStackTrace();
			return 0;
		}
		virtualWalletMapper.updateBalance(walletId, wallet.balance());
		transaction.setAmount(amount);
		transaction.setWalletId(walletId);
		transaction.setFromWalletId(walletId);
		transaction.setToWalletId(null);
		transaction.setStatus(TransactionStatus.DEBIT_SUCCESS);
        transaction.setCreateTime(CommonUtil.getCurrentDate());
		int result=transactionMapper.saveTransaction(transaction);
		return result;
	}

	//充值
	@Override
	public int credit(Integer walletId, BigDecimal amount) {
		VirtualWallet wallet = virtualWalletMapper.getVirtualWallet(walletId);
		BigDecimal balance=virtualWalletMapper.getBalance(walletId);
        VirtualWalletTransaction transaction = new VirtualWalletTransaction();

		try {
			wallet.credit(amount);
		} catch (InvalidAmountException e) {
			transaction.setStatus(TransactionStatus.CREDIT_FAILED);
            e.printStackTrace();
			return 0;
		}

		virtualWalletMapper.updateBalance(walletId,balance);

		transaction.setAmount(amount);
		transaction.setWalletId(walletId);
		transaction.setFromWalletId(null);
		transaction.setToWalletId(walletId);
        transaction.setCreateTime(CommonUtil.getCurrentDate());
		transaction.setStatus(TransactionStatus.CREDIT_SUCCESS);
		int result=transactionMapper.saveTransaction(transaction);
		return result;
	}

	//支付
	@Override
	public int transfer(Integer fromWalletId, Integer toWalletId, BigDecimal amount, Integer orderId) {
		VirtualWallet fromwallet = virtualWalletMapper.getVirtualWallet(fromWalletId);
		BVirtualWallet towallet = bvirtualWalletMapper.getVirtualWallet(toWalletId);
        VirtualWalletTransaction transaction = new VirtualWalletTransaction();
        int result=0;
        transaction.setStatus(TransactionStatus.TO_BE_PAY);
		try {
			fromwallet.debit(amount);
		} catch (InsufficientBalanceException e) {
			transaction.updateStatus(transaction.getTransactionId(), TransactionStatus.FAILED);
            e.printStackTrace();
            return 0;
		}

		try {
			towallet.credit(amount);
		} catch (InvalidAmountException e) {
			transaction.updateStatus(transaction.getTransactionId(), TransactionStatus.FAILED);
            e.printStackTrace();
			return 0;
		}

		virtualWalletMapper.updateBalance(fromWalletId, fromwallet.balance());
		bvirtualWalletMapper.updateBalance(toWalletId, towallet.balance());
		
		transaction.setAmount(amount);
		transaction.setWalletId(fromWalletId);
		transaction.setFromWalletId(fromWalletId);
		transaction.setToWalletId(toWalletId);
        transaction.setCreateTime(CommonUtil.getCurrentDate());
		transaction.updateStatus(transaction.getTransactionId(), TransactionStatus.PAID);
		result=transactionMapper.saveTransaction(transaction);

			//修改订单状态
		result=ordersMapper.turnOrderState(orderId);

		return result;
	}
}
