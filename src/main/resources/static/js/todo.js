const modal = document.getElementById("todo-modal");
const openBtn = document.getElementById("todo-new");
const closeBtn = document.getElementById("todo-modal-close");
const cancelBtn = document.getElementById("todo-cancel");
const form = document.getElementById("todo-form");
const columns = Array.from(document.querySelectorAll(".todo-column"));
const cards = Array.from(document.querySelectorAll(".todo-card"));

const updateCounts = () => {
  columns.forEach((column) => {
    const list = column.querySelector(".todo-list");
    const count = column.querySelector(".todo-count");
    const empty = column.querySelector(".todo-empty");
    if (!list || !count) return;
    const items = list.querySelectorAll(".todo-card");
    count.textContent = items.length.toString();
    if (empty) {
      empty.style.display = items.length === 0 ? "block" : "none";
    }
  });
};

const bindDrag = (card) => {
  card.addEventListener("dragstart", (event) => {
    event.dataTransfer.effectAllowed = "move";
    event.dataTransfer.setData("text/plain", card.dataset.id);
    event.dataTransfer.setData("from-status", card.dataset.status);
  });
};

const openModal = () => {
  modal.classList.remove("hidden");
  modal.classList.add("flex");
};

const closeModal = () => {
  modal.classList.add("hidden");
  modal.classList.remove("flex");
};

cards.forEach(bindDrag);

if (openBtn) openBtn.addEventListener("click", openModal);
if (closeBtn) closeBtn.addEventListener("click", closeModal);
if (cancelBtn) cancelBtn.addEventListener("click", closeModal);
if (modal) {
  modal.addEventListener("click", (event) => {
    if (event.target === modal) closeModal();
  });
}

if (form) {
  form.addEventListener("submit", async (event) => {
    event.preventDefault();
    const payload = {
      title: document.getElementById("todo-title").value,
      description: document.getElementById("todo-desc").value,
      status: document.getElementById("todo-status").value,
    };
    try {
      const response = await fetch("/api/todos", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(payload),
      });
      if (!response.ok) {
        throw new Error("Failed to create todo");
      }
      closeModal();
      window.location.reload();
    } catch (err) {
      alert("Could not create todo. Please try again.");
    }
  });
}

columns.forEach((column) => {
  column.addEventListener("dragover", (event) => {
    event.preventDefault();
    column.classList.add("ring-1", "ring-[color:var(--accent)]");
  });

  column.addEventListener("dragleave", () => {
    column.classList.remove("ring-1", "ring-[color:var(--accent)]");
  });

  column.addEventListener("drop", async (event) => {
    event.preventDefault();
    column.classList.remove("ring-1", "ring-[color:var(--accent)]");
    const todoId = event.dataTransfer.getData("text/plain");
    const fromStatus = event.dataTransfer.getData("from-status");
    const toStatus = column.dataset.status;
    if (!todoId || !toStatus || fromStatus === toStatus) {
      return;
    }
    try {
      const response = await fetch(`/api/todos/${todoId}`, {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ status: toStatus }),
      });
      if (!response.ok) {
        throw new Error("Failed to update todo");
      }
      const card = document.querySelector(`.todo-card[data-id='${todoId}']`);
      const targetList = column.querySelector(".todo-list");
      if (card && targetList) {
        card.dataset.status = toStatus;
        targetList.appendChild(card);
        updateCounts();
      }
    } catch (err) {
      alert("Could not move todo. Please try again.");
    }
  });
});

updateCounts();
