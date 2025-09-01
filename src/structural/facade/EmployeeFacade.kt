package structural.facade

import structural.common.Employee

class EmployeeFacade {
    private var employeeDao: EmployeeDao = EmployeeDao()

    fun insert(employee: Employee){
        employeeDao.insert(employee)
    }

    fun getEmployeeById(id: Int){
        employeeDao.getEmployeeDetailsById(id)
    }

}