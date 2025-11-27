package com.Mobile.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Mobile.Doa.MobileDao;
import com.Mobile.Entity.MobileEntity;
import com.Mobile.globalExceptionHandler.NameNotFoundException;
import com.Mobile.globalExceptionHandler.PriceNotFoundException;
import com.Mobile.globalExceptionHandler.WarrantyNotFoundException;
import com.Mobile.globalExceptionHandler.ArithmeticException;
@Service
public class MobileService {
@Autowired
MobileDao md;
public String postAll(List<MobileEntity> a)
{
	return md.postAll(a);
}

public List<MobileEntity> getAll()
{
	return md.getAll();
}

public MobileEntity getById(Integer a)
{
	return md.getById(a);
}

public MobileEntity getById1(Integer a)
{
	return md.getById1(a);
}


public String update(MobileEntity m, Integer a)
{
	return md.update(m,a);
}

public String patch(MobileEntity mn, Integer a)
{
	return md.patch(mn,a);
}

public String deleteId(Integer a)
{
	return md.deleteId(a);
}

public String deleteIt(Integer a)
{
	return md.deleteIt(a);
}

public String deleted()
{
	return md.deleted();
}

//max price 
public Integer getMax() {
	List<MobileEntity> x = md.getAll();
		return x.stream().map(y->y.getPrice()).max(Comparable::compareTo).get();
	
}

//max price details
public MobileEntity getMax1() {
	List<MobileEntity> x = md.getAll();
		return x.stream().max(Comparator.comparing(MobileEntity::getPrice)).get();
	
}

//second maximum price details
public MobileEntity getMax2() {
	List<MobileEntity> x = md.getAll();
		return x.stream().sorted(Comparator.comparing(MobileEntity::getPrice).reversed()).skip(1).findFirst().get();
	
}

//Ascending order brand name, list
public List<MobileEntity> getAcc() {
	List<MobileEntity> x = md.getAll();
		return x.stream().sorted(Comparator.comparing(MobileEntity::getBrand)).collect(Collectors.toList());
	
}

//Brand name count
public Map<String,Long> getBc() {
	List<MobileEntity> x = md.getAll();
		return x.stream().collect(Collectors.groupingBy(y->y.getBrand(),Collectors.counting()));
	
}

//3rd minimum price details
public MobileEntity getMin3() {
	List<MobileEntity> x = md.getAll();
		return x.stream().sorted(Comparator.comparing(MobileEntity::getPrice)).skip(2).findFirst().get();
	
}

//2nd maximum details but without duplicates
public List<MobileEntity> getMax22() {
	List<MobileEntity> x = md.getAll();
	Integer a = x.stream().map(y->y.getPrice()).sorted(Comparator.reverseOrder()).distinct().skip(1).findFirst().get();
		return x.stream().filter(y->y.getPrice()==a).collect(Collectors.toList());
	
}
//find max price//Query
public Integer getMax6() {
	return md.getMax6();
}

//Max price details//Query
public List<MobileEntity> getMax7() {
	return md.getMax7();
}

//Filter by brand (having double entry in table so return List)//Query
public List<MobileEntity> getBl(){
	return md.getBl();
}

//Price B/W//Query
public List<MobileEntity> getPb() {
	return md.getPb();
}

public List<MobileEntity> brandDetails(String a){
	return md.brandDetails(a);
}

public List<MobileEntity> brands(Integer a , Integer b){
	return md.brands(a,b);
}
public List<MobileEntity> getB1(){
	return md.getB1();
}
public List<MobileEntity> getB2(){
	return md.getB2();
}

public List<MobileEntity> get2max(){
	return md.get2max();
}

public List<MobileEntity> getValue(){
	return md.getValue();
}

public List<MobileEntity> getBname(String c){
	return md.getBname(c);
}


public List<MobileEntity> getBdet(Integer a , Integer b){
	return md.getBdet(a,b);
}

public List<MobileEntity> getMpc(){
	return md.getMpc();
}

public List<MobileEntity> getBw(Integer a, Integer b){
	return md.getBw(a,b);
}

//Exception

public List<MobileEntity> getExcept(String a)
	throws NameNotFoundException {
	
	List<MobileEntity> x = md.getExcept(a);
	
	if(x.isEmpty())
	{
		throw new NameNotFoundException ("Name Not Found");
	}
	else {
		return md.getExcept(a);
	}
}

public List<MobileEntity> getExceptP(Integer a)
		throws PriceNotFoundException {
		
		List<MobileEntity> x = md.getExceptP(a);
		
		if(x.isEmpty())
		{
			throw new PriceNotFoundException ("Price Not Found");
		}
		else {
			return md.getExceptP(a);
		}
	}


public List<MobileEntity> getW(Integer b)
		throws WarrantyNotFoundException {
		
	List<MobileEntity> list = md.getW(b);

    for (MobileEntity x : list) {
        if (x.getPrice() > b) {
            throw new WarrantyNotFoundException("Warranty Not Found: Price " + x.getPrice() + " exceeds " + b);
        }
    }

    return list;
}



public List<MobileEntity> getAr(Integer a)throws ArithmeticException {
	if (a == 0) {
        throw new ArithmeticException("No discount available");
    } else {
	List<MobileEntity> all = md.getAr();
	
	return all.stream().peek(m -> m.setPrice(m.getPrice()-(m.getPrice() / a))).collect(Collectors.toList());
}
}

public List<MobileEntity> getValueG(){
	return md.getValueG();
}





}
