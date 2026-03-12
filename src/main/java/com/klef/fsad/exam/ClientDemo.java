package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;

public class ClientDemo 
{

public static void main(String[] args) 
{

Configuration cfg = new Configuration();
cfg.configure();

SessionFactory sf = cfg.buildSessionFactory();
Session session = sf.openSession();

Transaction tx = session.beginTransaction();

Invoice i = new Invoice();

i.setId(1);
i.setName("Laptop Purchase");
i.setDate("12-03-2026");
i.setStatus("Paid");

session.save(i);

tx.commit();

Query q = session.createQuery("from Invoice");

List<Invoice> list = q.list();

for(Invoice inv : list)
{
System.out.println(inv.getId()+" "+inv.getName()+" "+inv.getDate()+" "+inv.getStatus());
}

session.close();
sf.close();

}

}