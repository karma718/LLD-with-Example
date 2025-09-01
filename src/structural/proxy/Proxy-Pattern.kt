package structural.proxy

import structural.common.Employee


//Client
fun main(){

  try {
      val employeeDao = EmployeeDaoProxy()
      employeeDao.create("ADMIN", Employee("Karma", 10, "email-id"))

  }catch (e: Exception){
      print(e.message)
  }
}