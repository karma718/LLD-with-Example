package structural.composite

import structural.composite.solution.Directory
import structural.composite.solution.File

// Client
fun main(){
    val movieDirectory = Directory("Movies")

    val border = File("Border")
    movieDirectory.add(border)

    val comedyMovieDirectory = Directory("Comedy Movies")
    comedyMovieDirectory.add(File("Hulchul"))
    comedyMovieDirectory.add(File("Hungama"))
    comedyMovieDirectory.add(File("Hera Pheri"))

    movieDirectory.add(comedyMovieDirectory)

    movieDirectory.ls()
}