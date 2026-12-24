const sentence =  "This is a list of items: cherries, limes, oranges, apples.";

const start = sentence.indexOf(":");
const end = sentence.indexOf(".", start + 1);

console.log(start)
console.log(end)

const itemsString = sentence.slice(start + 1, end).trim();
const itemsArray = itemsString.split(",").map(item => item.trim());

console.log(itemsArray); // ["cherries", "limes", "oranges", "apples"]