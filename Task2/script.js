const MAX_ATTEMPTS = 7;
const $ = id => document.getElementById(id);
let secret, attempts, low, high, totalScore = 0;

function newGame() {
  secret = Math.floor(Math.random() * 100) + 1;
  attempts = 0;
  low = 1;
  high = 100;
  $("message").textContent = "I picked a number from 1 to 100.";
  $("guess").disabled = $("submit").disabled = false;
  $("guess").value = "";
  $("again").hidden = true;
  update();
  $("guess").focus();
}

function update() {
  $("low").textContent = low;
  $("high").textContent = high;
  $("range").style.left = (low - 1) + "%";
  $("range").style.width = (high - low + 1) + "%";
  $("lives").textContent = "●".repeat(MAX_ATTEMPTS - attempts) + "○".repeat(attempts);
  $("score").textContent = totalScore;
}

function finish(text) {
  $("message").textContent = text;
  $("guess").disabled = $("submit").disabled = true;
  $("again").hidden = false;
}

$("form").addEventListener("submit", e => {
  e.preventDefault();
  const guess = Number($("guess").value);
  if (!Number.isInteger(guess) || guess < 1 || guess > 100) return;
  attempts++;

  if (guess === secret) {
    const score = (8 - attempts) * 10;
    totalScore += score;
    finish(`Correct in ${attempts} attempts! You got ${score} points.`);
  } else {
    if (guess > secret) high = Math.min(high, guess - 1);
    else low = Math.max(low, guess + 1);

    if (attempts === MAX_ATTEMPTS) finish(`Game over! The number was ${secret}.`);
    else $("message").textContent = guess > secret ? "Too high! Try lower." : "Too low! Try higher.";
  }
  $("guess").value = "";
  update();
});

$("again").addEventListener("click", newGame);
newGame();
