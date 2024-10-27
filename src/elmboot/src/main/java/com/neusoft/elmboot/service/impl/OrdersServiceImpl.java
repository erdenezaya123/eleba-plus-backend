package com.neusoft.elmboot.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.neusoft.elmboot.mapper.CartMapper;
import com.neusoft.elmboot.mapper.OrderDetailetMapper;
import com.neusoft.elmboot.mapper.OrdersMapper;
import com.neusoft.elmboot.po.Cart;
import com.neusoft.elmboot.po.OrderDetailet;
import com.neusoft.elmboot.po.Orders;
import com.neusoft.elmboot.service.OrdersService;
import com.neusoft.elmboot.util.CommonUtil;

@Service
public class OrdersServiceImpl implements OrdersService{
	
	@Autowired
	private CartMapper cartMapper;
	@Autowired
	private OrdersMapper ordersMapper;
	@Autowired
	private OrderDetailetMapper orderDetailetMapper;

	@Override
	@Transactional
	public int createOrders(Orders orders) {
		// 验证订单对象是否为空
		if (orders == null) {
			throw new IllegalArgumentException("订单对象不能为空");
		}

		// 验证订单中的必要字段是否有效
		if (orders.getUserId() == null || orders.getBusinessId() == null) {
			throw new IllegalArgumentException("用户ID和商家ID不能为空");
		}

		//1、查询当前用户购物车中当前商家的所有食品
		Cart cart = new Cart();
		cart.setUserId(orders.getUserId());
		cart.setBusinessId(orders.getBusinessId());
		List<Cart> cartList = cartMapper.listCart(cart);
		// 验证购物车是否为空
		if (cartList == null || cartList.isEmpty()) {
			throw new IllegalArgumentException("购物车不能为空");
		}
		
		//2、创建订单（返回生成的订单编号）
		orders.setOrderDate(CommonUtil.getCurrentDate());
		ordersMapper.saveOrders(orders);
		int orderId = orders.getOrderId();
		
		//3、批量添加订单明细
		List<OrderDetailet> list = new ArrayList<>();
		for(Cart c : cartList) {
			OrderDetailet od = new OrderDetailet();
			od.setOrderId(orderId);
			od.setFoodId(c.getFoodId());
			od.setQuantity(c.getQuantity());
			list.add(od);
		}
		orderDetailetMapper.saveOrderDetailetBatch(list);
		
		//4、从购物车表中删除相关食品信息
		cartMapper.removeCart(cart);
		
		return orderId;
	}
	
	@Override
	public Orders getOrdersById(Integer orderId) {
		return ordersMapper.getOrdersById(orderId);
	}
	
	@Override
	public List<Orders> listOrdersByUserId(String userId){
		return ordersMapper.listOrdersByUserId(userId);
	}

	@Override
	public void pay(Integer orderId) {
		// 1. 检查订单是否存在
		Orders order = ordersMapper.getOrdersById(orderId);
		if (order == null) {
			throw new RuntimeException("Order not found with id: " + orderId);
		}

		// 2. 检查订单是否已经支付
		if (order.getIsPaid()) {
			throw new RuntimeException("Order is already paid: " + orderId);
		}

		// 3. 调用支付服务进行支付
		boolean paymentResult = processPayment(orderId, order.getTotalAmount());
		if (!paymentResult) {
			throw new RuntimeException("Payment failed for order: " + orderId);
		}


	}

	private boolean processPayment(Integer orderId, double amount) {
		// 模拟支付处理逻辑
		System.out.println("Processing payment for order " + orderId + " with amount " + amount);
		// 返回支付结果
		return true; // 假设支付成功
	}

	@Override
	public int turnOrderState(Integer orderId) {
		return ordersMapper.turnOrderState(orderId);
	}
}
