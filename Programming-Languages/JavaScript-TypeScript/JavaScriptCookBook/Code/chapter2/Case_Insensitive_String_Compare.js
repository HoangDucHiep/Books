const str1 = "Hello";
const str2 = "héllo";

if (str1.localeCompare(str2, undefined, { sensitivity: 'base' }) === 0) {
    console.log("The strings are equal. (case insensitive)");
} else {
    console.log("The strings are not equal.");
}

if (str1.localeCompare(str2, undefined, { sensitivity: 'accent' }) === 0) {
    console.log("The strings are equal  (case insensitive with accent sensitivity).");
} else {
    console.log("The strings are not equal.");
}

