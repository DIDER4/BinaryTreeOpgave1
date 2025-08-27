# BinaryTreeOpgave1

This project implements a simple Binary Search Tree (BST) with traversals, utilities, and a tiny runner.

What’s included
- BST with: insert, search, delete, preorder, inorder, postorder, isLeaf, isInternal, height, sum (Integer), findMin, findMax.
- Main program to build the specific tree from the assignment and print results.

Build and run
- In IntelliJ: Open the project, ensure a JDK is configured, and run bst.Main.
- From terminal (if JDK is available):
  - Windows (PowerShell):
    - `Set-Location -Path <project-dir>`
    - `New-Item -ItemType Directory -Path out -Force | Out-Null`
    - `javac -d out *.java`
    - `java -cp out bst.Main`

Tree construction (insertion order)
45, 22, 77, 11, 30, 90, 15, 25, 88

Traversals for the target tree
- Preorder: 45 22 11 15 30 25 77 90 88
- Inorder: 11 15 22 25 30 45 77 88 90
- Postorder: 15 11 25 30 22 88 90 77 45

Other results on the target tree
- isLeaf(15): true
- isLeaf(25): true
- isInternal(22): true
- isInternal(77): true
- Height (edges): 3
- Sum: 403
- Min: 11
- Max: 90

Complexities (n = number of nodes, h = tree height)
- insert/search/delete: O(h) (worst O(n), balanced average O(log n))
- preorder/inorder/postorder: O(n)
- isLeaf/isInternal (via search): O(h)
- height: O(n)
- sum: O(n)
- findMin/findMax: O(h)

Notes
- Height is measured in edges (empty tree = -1, single node = 0). If you prefer height in nodes, add 1 to the reported value for non-empty trees.

