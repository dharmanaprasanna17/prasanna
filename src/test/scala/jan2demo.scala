object jan2demo {
  def main(args: Array[String]): Unit = {


    var mymap = Map(1 -> "Prasanna", 2 -> "Raju", 3 -> "Devika")

//    print(mymap(3))
//    print(mymap.get(2))
//    print (mymap.getOrElse(1,"not found")  )
    for(key<-mymap.keys)
      {
        print(key)
      }
      for(value<-mymap.values)
        {
          print(value)
        }
  }
}

//libraryDependencies += "org.apache.spark" %% "spark-core" % "2.4.4"
//      println("")
//    else
//      println(" not divisible by 3 and 9 ")
//
//    }


