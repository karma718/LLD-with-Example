package structural.facade

import structural.common.Employee


class EmployeeClient {
   companion object {
       @JvmStatic
       fun main(args: Array<String>) {
           val employee = Employee("Karma", 1, "karma@abc.com")
           val employeeFacade = EmployeeFacade()
           employeeFacade.insert(employee)
       }
   }
}