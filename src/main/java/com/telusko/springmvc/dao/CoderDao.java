package com.telusko.springmvc.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.telusko.springmvc.model.Coder;

import jakarta.transaction.Transactional;

@Component
public class CoderDao {
	@Autowired
	private SessionFactory sessionFactory;

	@Transactional
	public void addCoder(Coder c) {
		Session session = sessionFactory.getCurrentSession();
		session.save(c);
	}
	
	@Transactional
	public List<Coder> getCoders() {
		Session session = sessionFactory.getCurrentSession();
		List<Coder> coders = session.createQuery("from Coder", Coder.class).list();
		return coders;
	}

	@Transactional
	public Coder getCoder(int cid) {
		Session session = sessionFactory.getCurrentSession();
		Coder c=session.get(Coder.class, cid);
		return c;
	}

}
