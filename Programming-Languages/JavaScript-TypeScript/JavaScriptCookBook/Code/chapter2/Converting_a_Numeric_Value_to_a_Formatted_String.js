let value = typeof (423).toFixed(2);
console.log(value)

// locale

const formatterVN = new Intl.NumberFormat('vn-VN', {
    style: 'currency',
    currency: 'VND',
});

const formatterUS = new Intl.NumberFormat('en-US', {
    style: 'currency',
    currency: 'USD',
    minimumFractionDigits: 2,
    maximumFractionDigits: 2,
});


const someValue = 1234567;
const moneyStringVN = formatterVN.format(someValue);
console.log(moneyStringVN); // "1.234.567,00 ₫"

const moneyStringUS = formatterUS.format(someValue);
console.log(moneyStringUS); // "$1,234,567.00"