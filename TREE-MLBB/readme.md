## observing question & answer

### question
1. What is the root node in this program?
2. Which nodes are leaf nodes?
3. Why is children stored as a List<ItemNode> instead of a single variable?
4. What is the difference between a linear structure and a tree structure in this example?
5. How does recursion help when working with trees?
6. What path is printed when searching for Corrosion Scythe?

### answer
1. the root node is the start build node. It is the very first node created in the main method and serves as the entry point for all possible item paths which is in tree terminology, it has no parent.
2. Leaf nodes are the "end of the line" items that don't lead to any further purchases. these are: 
* blade of dispair (malefic roar end branch) 
* immortality (wind of nature end branch) 
* haas claw (windtalker direct branch) 
* corrosion scythe (golden staff end branch) 
* windtalker (second instance under hunter Sword)
3. when we used a single variable, the structure would be a linkedlist, so every item could only lead to one next item. By using a list<ItemNode>, it allow for branching. the lets one item like windtalker have multiple potential follow-ups, which is exactly how situational builds work.
4. * linear Structure: its a straight line (1 → 2 → 3 → 4 → 5 → 6). You buy them in that exact order every time, regardless of what's happening in the game.
* tree Structure: represents the decision-making. showing that after buying the first core item, you have a what they say fork in the road, and if the enemy has high physical burst, you branch toward Wind of Nature; if they are building tanky, you branch toward Malefic Roar.
5. trees are recursive data structures because every child node is essentially the root of its own smaller tree. reccursion is the most efficient way to navigate them becaus you don't need to know how many items are in a build path beforehand instead of writing complex nested loops for every possible level of the tree, a single recursive function can handle any of that.
6. the <findPath> method will trace the specific lineage of that item from the start. so the ouput will be: start build -> demon hunter -> golden staff -> corrosion scythe

## reflection

Here is a short reflection based on your experience with the lab:

### Reflection on the Tree Data Structure Lab

A tree is significantly more suitable than an array for representing item builds because arrays are linear. While an array can only represent single fixed path, a tree can branched the item build on a real match, where one starting item can lead to several situational choices based on the challenge user face during the match.

implementing the <printAllBuildPaths> method was the helpful part for understanding recursion and backtracking. just by learning how the code go into a branch, prints a complete build, and then get to bottom structure by removing the last item to explore a new path made the behavior of the call stack feel much more tangible. one of the challenge during tracing was keeping track of the trees height and state; it can be mentally taxing to visualize how the program compares multiple branch depths simultaneously to return a single maximum value. however once the recursive logic clicked, it became clear how a few lines of code can navigate an complex decisions.


## NOTES:

this assignment was helped during production by AI and 100% made by me, and by the time i submit this i didnt get approve. with all due respect, i hope im getting better by learning and finishing this assignment and maximize my time and productivity to get an approval on the next assigment.

_yours sincerely, Rikar._