const storyText = 'I know not where I was born, save that the castle was' + 
' infinitely old and infinitely horrible.';

const changed = storyText.replaceAll('infinitely', 'somewhat').replaceAll('castle', 'house');

console.log(changed)

// use regex

const originalString = 'Now is the time, this is the tame';
const regex = /t\w{2}e/g;
const newString = originalString.replaceAll(regex, 'place');

console.log(newString); // "Now is the place, this is the place"