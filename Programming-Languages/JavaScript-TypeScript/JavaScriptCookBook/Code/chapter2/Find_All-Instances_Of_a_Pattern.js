const searchString = 'Now is the time and this is the time and that is the time';
const regex = /t\w*e/g;

const matches = searchString.matchAll(regex);

for (const match of matches) {
    console.log(`Found match: ${match[0]} at index ${match.index}`);
}

console.log(Array.from(matches).toString()); // [object Array]