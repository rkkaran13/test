package com.Mobile.Doa;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

import com.Mobile.Entity.MobileEntity;
import com.Mobile.Repository.MobileRepository;

@Repository
public class MobileDao {
@Autowired
MobileRepository mr;
public String postAll(List<MobileEntity> a)
{
	mr.saveAll(a);
	return "Saved Sucessfully";
}

public List<MobileEntity> getAll()
{
	return mr.findAll();
}

public MobileEntity getById(Integer a)
{
	return mr.findById(a).orElse(null);
}

public MobileEntity getById1(Integer a)
{
	return mr.findById(a).orElse(null);
}

public String update(MobileEntity m, Integer a)
{
	MobileEntity x = mr.findById(a).get();
	x.setBrand(m.getBrand());
	x.setPrice(m.getPrice());
	x.setWarranty(m.getWarranty());
	x.setSize(m.getSize());
	x.setColor(m.getColor());
	
	mr.save(x);
	return "Updated Sucessfully";

}

public String patch(MobileEntity mn, Integer a)
{
	MobileEntity x = mr.findById(a).get();
	x.setBrand(mn.getBrand());

	mr.save(x);
	return "Updated Sucessfully";

}
public String deleteId(Integer a)
{
	 mr.deleteById(a);
	 return "Deleted Sucessfully";
}

public String deleteIt(Integer a)
{
	MobileEntity x=mr.findById(a).get();
	 mr.delete(x);
	 return "Deleted Sucessfully";
}

public String deleted()
{
	 mr.deleteAll();
	 return "Deleted All Values";
}

public Integer getMax6() {
	return mr.getMax6();
}

public List<MobileEntity> getMax7() {
	return mr.getMax7();
}

public List<MobileEntity> getBl() {
	return mr.getBl();
}

public List<MobileEntity> getPb(){
	return mr.getPb();
}

public List<MobileEntity> brandDetails(String a){
	return mr.brandDetails(a); 
}

public List<MobileEntity> brands(Integer a, Integer b){
	return mr.brands(a,b); 
}

public List<MobileEntity> getB1(){
	return mr.getB1();
}

public List<MobileEntity> getB2(){
	return mr.getB2();
}

public List<MobileEntity> get2max(){
	return mr.get2max();
}

public List<MobileEntity> getValue(){
	return mr.getValue();
}

public List<MobileEntity> getBname(String c){
	return mr.getBname(c);
}
public List<MobileEntity> getBdet(Integer a , Integer b){
	return mr.getBdet(a,b);
}

public List<MobileEntity> getMpc(){
	return mr.getMpc();
}

public List<MobileEntity> getBw(Integer a , Integer b){
	return mr.getBw(a,b);
}

public List<MobileEntity> getExcept (String a)
{
	return mr.getExcept(a);
}

public List<MobileEntity> getExceptP(Integer a)
{
	return mr.getExceptP(a);
}


public List<MobileEntity> getW(Integer b)
{
	return mr.getW(b);
}


public List<MobileEntity> getAr()
{
	return mr.getAr();
}

public List<MobileEntity> getValueG(){
	return mr.getValueG();
}





}
