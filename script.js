
const button = document.getElementById("clickButton");

const message = document.getElementById("loveMessage");

button.addEventListener("click", function() {

    button.style.display = "none";

    message.classList.remove("hidden");

});
