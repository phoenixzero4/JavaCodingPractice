package leetcode.medium;

/**
 * Phoenix
 * Nov 27 2026
 */

/**
 * PROBLEM DESCRIPTION
 * Given the root of a binary search tree (BST), where the values of exactly two nodes of the
 * tree were swapped by mistake, recover the tree without changing its structure. -- Another
 * fantastic leetcode problem.
 */

public class RecoverBinarySearchTree {

  public static TreeNode recoverTree( TreeNode root ) {

    TreeNode current = root;
    while ( current.left != null ) {

      if ( current.left.val > current.val ) {
        TreeNode temp = current.left;
        temp.left = current;
        current.left = temp;
        return root;
      }

      if ( current.right != null ) {
        if ( current.right.val < current.val ) {
          TreeNode temp = current.right;
          temp.right = current;
          current.right = temp;
          return root;
        }
        else {
          return recoverTree( current );
        }
      }
    }

    return root;
  }

  static void main( String[] args ) {

  }

  class TreeNode {
    int val;
    TreeNode left, right;

    TreeNode() {}

    TreeNode( int val ) {

      this.val = val;
    }

    TreeNode( int val, TreeNode left, TreeNode right ) {

      this.val = val;
      this.left = left;
      this.right = right;
    }
  }
}
