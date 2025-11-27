package com.Mobile.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.Mobile.Entity.MobileEntity;

public interface
MobileRepository extends JpaRepository<MobileEntity,Integer> {

	//find max price
	
	@Query (value="Select max(price) from mobiledb.mobiletable",nativeQuery=true)
public Integer getMax6();

	//Max price details
	
    @Query (value="Select*from mobiledb.mobiletable where price=(SELECT max(price) from mobiledb.mobiletable)",nativeQuery=true)
public List<MobileEntity> getMax7();
    
    //Filter by brand (having double entry in table so return List)
    
    @Query(value="Select*From mobiledb.mobiletable Where brand Like 'Oneplus'",nativeQuery=true)
 public List<MobileEntity> getBl();
	
    //Price B/W
    
	@Query(value="select*from mobiledb.mobiletable where price between 25000 and 30000",nativeQuery=true)
public List<MobileEntity> getPb();
	
	//Values get from user//path variable
	
	@Query(value="select*from mobiledb.mobiletable where brand=?1",nativeQuery=true)
public List<MobileEntity> brandDetails(String a);
	
	//Price Between// path variable
	
	@Query(value="select*from mobiledb.mobiletable where price BETWEEN ?1 and ?2 ",nativeQuery=true)
	public List<MobileEntity> brands(Integer a , Integer b);
	
	
	@Query(value="Select*From mobiledb.mobiletable Where brand Like 'N%'",nativeQuery=true)
	 public List<MobileEntity> getB1();
	
	@Query(value="Select*From mobiledb.mobiletable Where brand Like '%a'",nativeQuery=true)
	 public List<MobileEntity> getB2();
	
	@Query(value="select*from mobiledb.mobiletable WHERE price=(select max(price) from mobiledb.mobiletable where price<(select max(price) from mobiledb.mobiletable where price))",nativeQuery=true)
	public List<MobileEntity> get2max();
	
	//JPQL QUERY
	
	//get all details
	@Query(value="select e from MobileEntity e")
	public List<MobileEntity> getValue();
	
	//find particular brand details
	@Query(value="select e from MobileEntity e where e.brand=?1")
	public List<MobileEntity> getBname(String c);

	//between price details
	@Query(value="select e from MobileEntity e where e.price BETWEEN ?1 and ?2")
	public List<MobileEntity> getBdet(Integer a , Integer b);
	
	//max price details
	@Query(value="select e from MobileEntity e where e.price=(select max(f.price) from MobileEntity f)")
	public List<MobileEntity> getMpc();
	
	
	@Query(value="select e from MobileEntity e where e.price BETWEEN :a and :b")
			public List<MobileEntity> getBw(@Param("a")Integer a ,@Param("b") Integer b);
	
	//Exception
	
	@Query(value="select*from mobiledb.mobiletable where brand=?1", nativeQuery=true)
			public List<MobileEntity> getExcept(String a);
	
	@Query(value="select*from mobiledb.mobiletable where price=?1", nativeQuery=true)
	public List<MobileEntity> getExceptP(Integer a);
	
	@Query(value="select*from mobiledb.mobiletable where price=?1 ", nativeQuery=true)
	public List<MobileEntity> getW(Integer b);
	
	
	@Query(value = "SELECT * FROM mobiletable", nativeQuery = true)
    List<MobileEntity> getAr();

	
	//GIT project test - get all details
		@Query(value="select e from MobileEntity e")
		public List<MobileEntity> getValueG();
	
	
	
	
	
}