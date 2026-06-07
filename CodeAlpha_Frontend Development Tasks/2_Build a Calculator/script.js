let display = document.getElementById("display");

function val(v) {
  display.value += v;
}

function clr() {
  display.value = "";
}

function calc() {
  display.value = eval(display.value);
}
