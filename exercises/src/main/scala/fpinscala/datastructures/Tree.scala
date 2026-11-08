package fpinscala.datastructures

sealed trait Tree[+A]
case class Leaf[A](value: A) extends Tree[A]
case class Branch[A](left: Tree[A], right: Tree[A]) extends Tree[A]


object Tree {

  def size[A](tree: Tree[A]): Int = {
    tree match {
      case Leaf(_) => 1
      case Branch(l, r) => size(l) + size(r) + 1
    }
  }

  def maximum(tree: Tree[Int]): Int = {
    def getMax(subTree: Tree[Int], currentMax: Int): Int =
      subTree match {
        case Leaf(a) => a max currentMax
        case Branch(l, r) => getMax(l, currentMax) max getMax(r, currentMax)
      }

    getMax(tree, Int.MinValue)
  }

  def depth[A](tree: Tree[A]): Int = {
    tree match {
      case Leaf(_) => 0
      case Branch(l, r) => (depth(l) + 1) max (depth(r) + 1)
    }
  }

  def map[A, B](tree: Tree[A])(func: A => B): Tree[B] =
    tree match {
      case Leaf(a) => Leaf(func(a))
      case Branch(l, r) => 
        Branch(
          map(l)(func), 
          map(r)(func)
        )
    }

  //   def foldLeft[A,B](l: List[A], z: B)(f: (B, A) => B): B = l match {
  def fold[A, B](tree: Tree[A], z: B, accFunc: (A, B) => B): B = {
    tree match {
      case Leaf(a) => accFunc(a, z)
      case Branch(l, r) => {
        val foldedLeft = fold(l, z, accFunc) 
        fold(r, foldedLeft, accFunc)
      }
    }
  }
}