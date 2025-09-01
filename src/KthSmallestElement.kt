


fun smallestElementAtAGivenPosition(i: Int, array : IntArray): Int{
    var smallestInt : Int = 0
    val sortedArray = intArrayOf()
    sortedArray[0] = array[0]
    while(true){

    }

  array.forEachIndexed{i, a ->
      if(i == 0){
          sortedArray[i] = a
      }else {

      }
  }
}

fun main(){
    val array = intArrayOf(9,8,7,6,5,4,3,2,1)
    var i : Int = 3
    val x = smallestElementAtAGivenPosition(i, array)
}