package com.cg.BiteBeeFoodApplication.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.BiteBeeFoodApplication.entity.Orders;
import com.cg.BiteBeeFoodApplication.entity.User;
import com.cg.BiteBeeFoodApplication.repository.OrderRepository;

@Service
public class OrderServices {
	
	@Autowired
	OrderRepository repo;
	
	//1.Save order
	public void saveOrder(Orders order) {
		repo.save(order);
	}
	
	//2.Update Order
	public void updateOrder(int id,Orders order) {
		Orders o=repo.findById(id).get();
		o.setoName(order.getoName());
		o.setoPrice(order.getoPrice());
		o.setoQuality(order.getoQuality());
		o.setOrderDate(order.getOrderDate());
		o.setTotalAmount(order.getTotalAmount());
		o.setUser(order.getUser());
		repo.save(o);
	}
	
	//3.Delete Order
	public void deleteOrder(int id) {
		repo.deleteById(id);
	}
	
	//4.GetAll Order
	public List<Orders>getOrders(){
		List<Orders>list = repo.findAll();
		return list;
	}
	
	//5.GetOrder For User
	
	public List<Orders>getOrdersForUser(User user){
		return repo.findOrdersByUser(user);
	}
	
	//6.Get Order By Id
	public Orders getOrder(int id) {
		Orders order=repo.findById(id).get();
		return order;
	}
	

}
