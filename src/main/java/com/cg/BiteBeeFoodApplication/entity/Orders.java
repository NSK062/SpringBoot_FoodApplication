package com.cg.BiteBeeFoodApplication.entity;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class Orders {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int oid;
	private String oName;
	private double oPrice;
	private int oQuality;
	private Date orderDate;
	private double totalAmount;

	@ManyToOne
	@JoinColumn(name = "user_u_id")
	private User user;

	public Orders() {

	}

	public Orders(int oid, String oName, double oPrice, int oQuality, Date orderDate, double totalAmount) {
		super();
		this.oid = oid;
		this.oName = oName;
		this.oPrice = oPrice;
		this.oQuality = oQuality;
		this.orderDate = orderDate;
		this.totalAmount = totalAmount;
	}

	public int getOid() {
		return oid;
	}

	public void setOid(int oid) {
		this.oid = oid;
	}

	public String getoName() {
		return oName;
	}

	public void setoName(String oName) {
		this.oName = oName;
	}

	public double getoPrice() {
		return oPrice;
	}

	public void setoPrice(double oPrice) {
		this.oPrice = oPrice;
	}

	public int getoQuality() {
		return oQuality;
	}

	public void setoQuality(int oQuality) {
		this.oQuality = oQuality;
	}

	public Date getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(Date orderDate) {
		this.orderDate = orderDate;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	@Override
	public String toString() {
		return "Orders [oid=" + oid + ", oName=" + oName + ", oPrice=" + oPrice + ", oQuality=" + oQuality
				+ ", orderDate=" + orderDate + ", totalAmount=" + totalAmount + ", user=" + user + "]";
	}

}
