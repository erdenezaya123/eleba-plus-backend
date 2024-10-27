package com.neusoft.elmboot.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Update;

import com.neusoft.elmboot.po.VirtualWalletTransaction;

@Mapper
public interface VirtualWalletTransactionMapper {
	
	@Insert("insert into virtualwallettransaction (transactionId, createTime, amount,status,fromWalletId,toWalletId,walletId) values (#{transactionId}, #{createTime},#{amount},#{status},#{fromWalletId},#{toWalletId},#{walletId})")
	@Options(useGeneratedKeys=true,keyProperty="transactionId",keyColumn="transactionId")
    public int saveTransaction(VirtualWalletTransaction transaction);//插入交易记录
    
	@Select("select * from virtualwallettransaction where walletId=#{walletId}")
	public List<VirtualWalletTransaction> listTransactionBywalletId(Integer walletId);//查询历史记录
	
    @Update("update virtualwallettransaction set status=#{transactionStatus} where transactionId=#{transactionId}")
	public int updateStatus(Integer transactionId, String transactionStatus);
}
