package fpinscala.datastructures

import org.scalatest.funsuite.AnyFunSuite

/**
 * Chapter 3: datastructures - List
 *
 * These tests encode the expected behavior of the exercises in
 * `List.scala`. They will fail until you implement the `???` stubs.
 */
class ListSpec extends AnyFunSuite {

  // Exercise 3.1: the pattern match result `x`
  test("the pattern match binds x to 3") {
    assert(List.x == 3)
  }

  // Exercise 3.2: tail
  test("tail drops the first element") {
    assert(List.tail(List(1, 2, 3)) == List(2, 3))
  }

  // Exercise 3.3: setHead
  test("setHead replaces the first element") {
    assert(List.setHead(List(1, 2, 3), 9) == List(9, 2, 3))
  }

  // Exercise 3.4: drop
  test("drop removes the first n elements") {
    assert(List.drop(List(1, 2, 3, 4), 2) == List(3, 4))
    assert(List.drop(List(1, 2), 5) == Nil)
  }

  // Exercise 3.5: dropWhile
  test("dropWhile removes the leading elements that match") {
    assert(List.dropWhile[Int](List(1, 2, 3, 4), _ < 3) == List(3, 4))
  }

  // Exercise 3.6: init
  test("init returns all but the last element") {
    assert(List.init(List(1, 2, 3, 4)) == List(1, 2, 3))
    assert(List.init(List()) == List(1, 2, 3))
  }

  // Exercise 3.9: length
  test("length counts the elements") {
    assert(List.length(List(1, 2, 3, 4)) == 4)
    assert(List.length(Nil) == 0)
  }

  // Exercise 3.10: foldLeft
  test("foldLeft folds from the left") {
    assert(List.foldLeft(List(1, 2, 3), 0)(_ + _) == 6)
    assert(List.foldLeft(List(1, 2, 3), "")(_ + _.toString) == "123")
  }

  test("reverse function") {
    assert(List.reverse(List(1,2,3)) == List(3,2,1))
  }

  // Exercise 3.18: map
  test("map applies f to every element") {
    assert(List.map(List(1, 2, 3))(_ + 1) == List(2, 3, 4))
  }

  test("foldRight exercise 3.8") {
    assert(List.foldRight(List(1,2,3), Nil: List[Int])(Cons(_, _)) == List(1,2))
  }

  test("concate list of lists") {
    val l = List(
      List(1,2,3),
      List(4,5,6),
      List(7,8,9)
    )
    assert(List.concat(l) == List(1,2,3,4,5,6,7,8,9))
  }

  test("plus 1") {
    val l = List(1,2,3,4,5,6)
    assert(List.add1(l) == List(2,3,4,5,6,7))
  }

  test("flatMapBrian") {
    val l = List(1,2,3)
    val f = (a: Int) => List(a,a)
    assert(List.flatMapBrian(l)(f) == List(1,1,2,2,3,3))
  }

  test("zip") {
    val l1 = List(1,2,3)
    val l2 = List(4,5,6)
    assert(List.zip(l1, l2) == List(5, 7, 9))
  }

  test("zipWith") {
    val l1 = List(1,2,3)
    val l2 = List("4","5","6")
    val addFunc: (Int, String) => String = _.toString + _
    val mulFunc: (Int, Int) => Int = _ * _

    assert(List.zipWith(l1, l2, addFunc) == List("14", "25", "36"))
    // assert(List.zipWith(l1, l2, mulFunc) == List(4, 10, 18))
  }

  test("hasSubsequenceTom") {
    val l1 = List(1,2,3,4,5)
    val l2 = List(2,3)
    
    assert(List.hasSubsequenceTom(l1, l2))
    assert(List.hasSubsequenceTom(l1, Nil))
    assert(List.hasSubsequenceTom(Nil, Nil))
  }
}
