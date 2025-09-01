package structural.facade

import structural.common.Employee

class EmployeeDao {

    fun insert(employee: Employee){
     println("Employee ${employee.name} is inserted")
    }
    fun update(employee: Employee){
        println("Employee ${employee.name} is updated")
    }
    fun getEmployeeDetailsById(id: Int){
        println("Employee details of employee no. $id")
    }
}