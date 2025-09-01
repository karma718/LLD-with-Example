package structural.proxy

import structural.common.Employee

//Proxy
class EmployeeDaoProxy: EmployeeDao {
    private var employeeDaoImpl = EmployeeDaoImpl()
    override fun create(client: String, employee: Employee) {
        if(client == "ADMIN"){
            employeeDaoImpl.create(client, employee)
        }else throw Exception("Access Denied")
    }

    override fun delete(client: String, employee: Employee) {
        if(client == "ADMIN"){
            employeeDaoImpl.delete(client, employee)
        }else throw Exception("Access Denied")
    }

    override fun get(name: String, id: Int): Employee {
        return employeeDaoImpl.get(name, id)
    }
}