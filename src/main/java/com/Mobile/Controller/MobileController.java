package com.Mobile.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Mobile.Entity.MobileEntity;
import com.Mobile.Service.MobileService;
import com.Mobile.globalExceptionHandler.NameNotFoundException;
import com.Mobile.globalExceptionHandler.PriceNotFoundException;
import com.Mobile.globalExceptionHandler.WarrantyNotFoundException;
import com.Mobile.globalExceptionHandler.ArithmeticException;


@RestController
@RequestMapping(value="/mob/api")
public class MobileController {
	@Autowired
	MobileService ms;
	@PostMapping(value="/postAll")
	public String postAll(@RequestBody List<MobileEntity> a)
	{
		return ms.postAll(a);
	}
	
	@GetMapping (value="/getAll")
	public List<MobileEntity> getAll()
	{
		return ms.getAll();
	}

	@GetMapping (value="/getAll/{a}")
	public MobileEntity getById(@PathVariable Integer a)
	{
		return ms.getById(a);
	}
	
	@GetMapping (value="/getAll1")
	public MobileEntity getById1(@RequestParam Integer a)
	{
		return ms.getById(a);
	}
	
	@PutMapping(value="/update/{a}")
	public String update(@RequestBody MobileEntity m , @PathVariable Integer a)
	{
		return ms.update(m,a);
	}
	
	@PatchMapping(value="/patch/{a}")
	public String patch(@RequestBody MobileEntity mn , @PathVariable Integer a)
	{
		return ms.patch(mn,a);
	}
	
	@DeleteMapping (value="/delete/{a}")
	public String deleteId(@PathVariable Integer a)
	{
		return ms.deleteId(a);
	}
	
	@DeleteMapping (value="/delete1/{a}")
	public String deleteIt(@PathVariable Integer a)
	{
		return ms.deleteIt(a);
	}
	
	@DeleteMapping (value="/deleteAl")
	public String deleted()
	{
		return ms.deleted();
	}
	
	//max price 
	
	@GetMapping (value="/getMax5")
	public Integer getMax() {
		return ms.getMax();
	}
	
	//max price details
	
	@GetMapping (value="/getMax1")
	public MobileEntity getMax1() {
		return ms.getMax1();
	}
	
	//second maximum price details
	
	@GetMapping (value="/getMax2")
	public MobileEntity getMax2() {
		return ms.getMax2();
	}
	
	//Ascending order brand name, list
	
	@GetMapping (value="/getAcc")
	public List<MobileEntity> getAcc() {
		return ms.getAcc();
	}
	
	//Brand name count
	
	@GetMapping (value="/getBc")
	public Map<String,Long> getBc() {
		return ms.getBc();
	}
	
	//3rd minimum price details
	
	@GetMapping (value="/getMin3")
	public MobileEntity getMin3() {
		return ms.getMin3();
	
	}
	
	
	@GetMapping (value="/getMax22")
	public List<MobileEntity> getMax22() {
		return ms.getMax22();
	}
	
	@GetMapping (value="/getMax76")
	public Integer getMax6() {
		return ms.getMax6();
	}
	
	@GetMapping (value="/getMax7")
	public List<MobileEntity> getMax7() {
		return ms.getMax7();
	}
	
	
	@GetMapping (value="/getBl")
	public List<MobileEntity> getBl(){
		return ms.getBl();
	}
	
	@GetMapping (value="/getPb")
	public List<MobileEntity> getPb(){
		return ms.getPb();
	}
	
	@GetMapping (value="/getBrandDetails/{a}")
	public List<MobileEntity> brandDetails(@PathVariable String a){
		return ms.brandDetails(a);
	}

	@GetMapping (value="/getBrands/{a}/{b}")
	public List<MobileEntity> brands(@PathVariable Integer a, @PathVariable Integer b){
		return ms.brands(a,b);
	}
	
	@GetMapping (value="/getSbrand")
	public List<MobileEntity> getB1(){
		return ms.getB1();
	}
	
	@GetMapping (value="/getEbrand")
	public List<MobileEntity> getB2(){
		return ms.getB2();
	}
	
	@GetMapping (value="/getSmaxx")
	public List<MobileEntity> get2max(){
		return ms.get2max();
	}
	
	@GetMapping(value="/getValue")
	public List<MobileEntity> getValue(){
		return ms.getValue();
	}
	
	
	@GetMapping(value="/getBname/{c}")
	public List<MobileEntity> getBname(@PathVariable String c){
		return ms.getBname(c);	}
	
	@GetMapping(value="/getBdet/{a}/{b}")
	public List<MobileEntity> getBdet(@PathVariable Integer a ,@PathVariable Integer b){
		return ms.getBdet(a,b);
	}
	
	@GetMapping (value="/getMpc")
	public List<MobileEntity> getMpc(){
		return ms.getMpc();
	}
	
	@GetMapping (value="getBw/{a}/{b}")
	public List<MobileEntity> getBw(@PathVariable Integer a, @PathVariable Integer b){
		return ms.getBw(a,b);
	}
	
	//Name not found exception
	
	@GetMapping (value="/get/{a}")
	public List<MobileEntity> getExcept(@PathVariable String a)throws NameNotFoundException{
		return ms.getExcept(a);
	}
	
	//Price not found exception
	
	@GetMapping (value="/getP/{a}")
	public List<MobileEntity> getExceptP(@PathVariable Integer a)throws PriceNotFoundException{
		return ms.getExceptP(a);
	}
	
	@GetMapping(value="/getW/{b}")
	public List<MobileEntity> getW(@PathVariable Integer b)throws WarrantyNotFoundException{
		return ms.getW(b);
	}
	
	
	@GetMapping (value="/getPg/{a}")
	public List<MobileEntity> getAr(@PathVariable Integer a)throws ArithmeticException{
		return ms.getAr(a);
		
	}
	
	
	@GetMapping (value="getGittest")
	public  List<MobileEntity> getValueG(){
		return ms.getValueG();
	}
	
	
	
	
	
}
