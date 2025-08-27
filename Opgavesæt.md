# BinaryTreeOpgave1

Opgaver onsdag d. 27. august
Brug den udleverede delvise implementation af et binært søgetræ [tree.zip] i følgende
delopgaver:
Opgave 1
1. Opbyg i en App et binært søgetræ svarende til figuren herunder.
   ![img.png](img.png)

Dvs. kald metoden insert med værdierne i træet i en passende rækkefølge.
2. I hvilken rækkefølge vil data i ovenstående træ blive udskrevet ved hhv preorder,
   inorder og postorder gennemløb? (det skal du tænke dig til)

3. Implementer ved testdrevet udvikling de tre træ gennemløb: preorder, inorder og
   postorder i klassen BST, idet hvert af gennemløbene skal udskrive knuderne i den
   angivne rækkefølge. 

- Opgave 2
   
    Implementer ved testdrevet udvikling nedenstående metoder i det udleverede binære træ.
   - `isLeaf //      der afgør om en knude er et blad`
   - `isInternal //  der afgør om en knuder er intern`
   - `height //      der returnerer højden på det binære søgetræ`


- Opgave 3
   
    Idet det kan antages at det binære træ indeholder Integer objekter, skal der til træet tilføjes
   og implementeres en metode, der beregner summer af indholdet i knuderne i træet.


- Opgave 4
   
    Tilføj nedenstående metoder i det udleverede binære søgetræ:
   - `findMax – metoden skal returnere det største element i søgetræet`
   - `findMin – metoden skal returnere det mindste element i søgetræet`
   
  Hvad er Store O (tidskompleksiteten) for ovenstående metoder?