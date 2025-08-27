# BinaryTreeOpgave1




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

