package com.pratice;

import javax.annotation.processing.Generated;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Table(name="Emp")
@Entity
public class employee {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	int emmid;
	@Column(name="name")
	String ename;
	int age;
	String address;
	public int getEmmid() {
		return emmid;
	}
	public void setEmmid(int emmid) {
		this.emmid = emmid;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	@Override
	public String toString() {
		return "employee [emmid=" + emmid + ", ename=" + ename + ", age=" + age + ", address=" + address + "]";
	}

}
