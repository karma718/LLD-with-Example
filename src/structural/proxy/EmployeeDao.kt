package structural.proxy

import structural.common.Employee
import kotlin.Exception

// Subject -Interface
interface EmployeeDao {

    @Throws(Exception::class)
    fun create(client: String, employee: Employee)

    @Throws(Exception::class)
    fun delete(client: String, employee: Employee)

    fun get(name: String, id: Int): Employee
}