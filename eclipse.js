const fs = require("fs");

const text = fs.readFileSync("eclipseAscii.txt", "utf8");

let i = 0;

const typing = setInterval(() => {
  process.stdout.write(text[i]);
  i++;

  if (i >= text.length) {
    clearInterval(typing);
  }
}, 0.2);
