package structural.proxy

import structural.common.Employee

//RealSubject - Class
class EmployeeDaoImpl: EmployeeDao {
    override fun create(client: String, employee: Employee) {
        println("Client: $client of employee: ${employee.name} is created")
    }

    override fun delete(client: String, employee: Employee) {
        println("Client: $client of employee: ${employee.name} is deleted")
    }

    override fun get(name: String, id: Int): Employee {
        return Employee(name, id, "")
    }

}