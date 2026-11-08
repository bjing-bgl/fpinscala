package fpinscala.datastructures

sealed trait List[+A] // `List` data type, parameterized on a type, `A`
case object Nil extends List[Nothing] // A `List` data constructor representing the empty list
/* Another data constructor, representing nonempty lists. Note that `tail` is another `List[A]`,
which may be `Nil` or another `Cons`.
 */
case class Cons[+A](head: A, tail: List[A]) extends List[A]

object List { // `List` companion object. Contains functions for creating and working with lists.
  def sum(ints: List[Int]): Int = ints match { // A function that uses pattern matching to add up a list of integers
    case Nil => 0 // The sum of the empty list is 0.
    case Cons(x,xs) => x + sum(xs) // The sum of a list starting with `x` is `x` plus the sum of the rest of the list.
  }

  def product(ds: List[Double]): Double = ds match {
    case Nil => 1.0
    case Cons(0.0, _) => 0.0
    case Cons(x,xs) => x * product(xs)
  }

  def apply[A](as: A*): List[A] = // Variadic function syntax
    if (as.isEmpty) Nil
    else Cons(as.head, apply(as.tail: _*))

  val x = List(1,2,3,4,5) match {
    case Cons(x, Cons(2, Cons(4, _))) => x
    case Nil => 42
    case Cons(x, Cons(y, Cons(3, Cons(4, _)))) => x + y
    case Cons(h, t) => h + sum(t)
    case _ => 101
  }

  def append[A](a1: List[A], a2: List[A]): List[A] =
    a1 match {
      case Nil => a2
      case Cons(h,t) => Cons(h, append(t, a2))
    }

def foldRight[A,B](as: List[A], z: B)(f: (A, B) => B): B = // Utility functions
    as match {
      case Nil => z
      case Cons(x, xs) => f(x, foldRight(xs, z)(f))
    }

  def sum2(ns: List[Int]) =
    foldRight(ns, 0)((x,y) => x + y)

  def product2(ns: List[Double]) =
    foldRight(ns, 1.0)(_ * _) // `_ * _` is more concise notation for `(x,y) => x * y`; see sidebar

  def tail[A](l: List[A]): List[A] = l match {
    case Nil => throw new RuntimeException("")
    case Cons(_, t) => t
  }

  def setHead[A](l: List[A], h: A): List[A] = l match {
    case Nil => Cons(h, Nil)
    case Cons(_, t) => Cons(h, t)
  }


  def drop[A](l: List[A], n: Int): List[A] = l match {
    case Nil => throw new Exception("")
    case Cons(h, t) if n > 0 => drop(t, n - 1)
    case _ => l
  }

  def dropWhile[A](l: List[A], f: A => Boolean): List[A] = ???

def init[A](l: List[A]): List[A] = l match {
    case Nil => throw new Exception("")
    case Cons(_, Nil) => Nil
    case Cons(h, t) => Cons(h, init(t))
  }

  def length[A](l: List[A]): Int = {
    foldRight(l, 0)((_, acc) => acc + 1) 
  }

  def length2[A](l: List[A]): Int = {
    foldLeft(l, 0)((acc, _) => acc + 1)
  }

  // def foldRight[A,B](as: List[A], z: B)(f: (A, B) => B): B = // Utility functions
  // def foldRight[A,B](as: List[A], z: B)(f: (A, B) => B): B = // Utility functions
  //   as match {
  //     case Nil => z
  //     case Cons(x, xs) => f(x, foldRight(xs, z)(f))
  //   }

  @annotation.tailrec
  def foldLeft[A,B](l: List[A], z: B)(f: (B, A) => B): B = l match {
      case Nil => z
      case Cons(x, xs) => foldLeft(xs, f(z, x))(f)
  }


  def reverse[A](as: List[A]): List[A] = foldLeft(as, Nil: List[A])((accumulated, current) => Cons(current, accumulated))

  // def foldRight[A,B](as: List[A], z: B)(f: (A, B) => B): B =

  def foldLeft2[A,B](l: List[A], z: B)(f: (B, A) => B): B = {
    def foldRightFunc(i: A, acc: B): B = f(acc, i)

    foldRight(l, z)(foldRightFunc(_, _))

  }

  def foldRight2[A,B](l: List[A], z: B)(f: (A, B) => B): B = 
    foldLeft(l, z)((acc: B, i: A) => f(i, acc))

  def append2[A](a1: List[A], a2: List[A]): List[A] = {
    foldRight(a1, a2)(Cons(_, _))
  }

  def concat[A](l: List[List[A]]): List[A] = {
    foldRight(l, Nil: List[A])(append2)
  }

  def add1(l: List[Int]): List[Int] = 
    foldRight(l, Nil: List[Int])((i: Int, acc: List[Int]) => Cons(i + 1, acc))

  def doubleValue(l: List[Double]): List[String] = 
    foldRight(l, Nil: List[String])((i: Double, acc: List[String]) => Cons(i.toString, acc))

  def map[A,B](l: List[A])(f: A => B): List[B] = l match {
    case Cons(h, t) => Cons(f(h), map(t)(f))
    case Nil => Nil
  }

  def filter[A](as: List[A])(f: A => Boolean): List[A] = {
    foldRight(as, Nil: List[A])((i: A, acc: List[A]) =>
      if (f(i)) Cons(i, acc)
      else acc
    )
  }

  // List(1,2,3)  f: Int => List[Int] = a => List(a,a,a)
  // List(List(1,1,1), List(2,2,2), List(3,3,3))
  // List(1,1,1,2,2,2,3,3,3)
  def flatMapBrian[A,B](as: List[A])(f: A => List[B]): List[B] = {
    // foldRight(as, Nil: List[B])((i: A, acc: List[B]) => append2(f(i), acc))
    as match {
      case Cons(h, t) => foldRight(f(h), flatMapBrian(t)(f))(Cons(_,_))
      case Nil => Nil
    }
  }

  // not checking array length intentionally
  def zip(as: List[Int], bs: List[Int]): List[Int] = 
    (as, bs) match {
      case (Cons(ah, at), Cons(bh, bt)) => Cons(ah + bh, zip(at, bt))
      case (Cons(_, _), Nil) => throw new Exception("error)")
      case (Nil, Cons(_, _)) => throw new Exception("error)")
      case (Nil, Nil) => Nil
    }


  def zipWith[A, B, C](as: List[A], bs: List[B], combineFunc: (A, B) => C): List[C] = 
    (as, bs) match {
      case (Cons(ah, at), Cons(bh, bt)) => Cons(combineFunc(ah, bh), zipWith(at, bt, combineFunc))
      case (Cons(_, _), Nil) => throw new Exception("error)")
      case (Nil, Cons(_, _)) => throw new Exception("error)")
      case (Nil, Nil) => Nil
    }

  // List (1,2,3,4,5)
  // List   (2,3)

  def all[A](l: List[A], pred: A => Boolean): Boolean = {
    l match {
      case Cons(h, t) => pred(h) && all(t, pred)
      case Nil => true
    }
  }

  def hasSubsequenceTom[A](sup: List[A], sub: List[A]): Boolean = {
        (sup, sub) match {
      case (Cons(ah, at), Cons(bh, bt)) => 
        if (ah == bh) hasSubsequenceTom(at, bt) 
        else hasSubsequenceTom(at, sub)
      case (Cons(_, _), Nil) => true
      case (Nil, Cons(_, _)) => false
      case (Nil, Nil) => true
    }
  }

  // def hasSubsequence[A](sup: List[A], sub: List[A]): Boolean = {
  //   def validateEqual(arg: (A, A)): Boolean = {
  //     arg._1 == arg._2
  //   }

  //   def getZipped(l1: List[A], l2: List[A]): List[Boolean] = zipWith(l1, l2, (a: A, b: A) => a == b)

  //   val zipped = getZipped(sup, sub)

  //   if (List.all(zipped, _ => true)) true
  //   else {
  //     sup match {
  //       case Cons(h, t) => if (getZipped(t, sub)
  //     }
  //   }
  // }

  

}
