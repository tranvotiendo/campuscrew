(() => {
  // Generic modal open/close via data-modal-open & data-modal-close
  document.querySelectorAll("[data-modal-open]").forEach((btn) => {
    btn.addEventListener("click", () => {
      const targetId = btn.getAttribute("data-modal-open");
      const modal = targetId ? document.getElementById(targetId) : null;
      if (modal) modal.hidden = false;
    });
  });

  document.querySelectorAll("[data-modal-close]").forEach((btn) => {
    btn.addEventListener("click", () => {
      const modal = btn.closest(".modal-backdrop");
      if (modal) modal.hidden = true;
    });
  });

  // Legacy dashboard modal buttons
  const legacyModal = document.getElementById("create-modal");
  const openCreateBtn = document.getElementById("open-create-modal");
  const cancelCreateBtn = document.getElementById("cancel-create-modal");
  if (openCreateBtn && legacyModal) {
    openCreateBtn.addEventListener("click", () => {
      legacyModal.hidden = false;
    });
  }
  if (cancelCreateBtn && legacyModal) {
    cancelCreateBtn.addEventListener("click", () => {
      legacyModal.hidden = true;
    });
  }

  // Close any modal on backdrop click or Escape
  document.querySelectorAll(".modal-backdrop").forEach((backdrop) => {
    backdrop.addEventListener("mousedown", (event) => {
      if (event.target === backdrop) backdrop.hidden = true;
    });
  });

  const searchInput = document.getElementById("search-input");
  document.addEventListener("keydown", (event) => {
    if (event.key === "Escape") {
      document.querySelectorAll(".modal-backdrop").forEach((m) => {
        m.hidden = true;
      });
    }
    if ((event.ctrlKey || event.metaKey) && event.key.toLowerCase() === "k") {
      event.preventDefault();
      if (searchInput) searchInput.focus();
    }
  });

  // Activity detail modal population
  const detailModal = document.getElementById("activity-detail-modal");
  if (detailModal) {
    document.querySelectorAll("[data-activity-detail]").forEach((btn) => {
      btn.addEventListener("click", () => {
        const id = btn.getAttribute("data-id") || "";
        const title = btn.getAttribute("data-title") || "";
        const club = btn.getAttribute("data-club") || "";
        const date = btn.getAttribute("data-date") || "";
        const time = btn.getAttribute("data-time") || "";
        const location = btn.getAttribute("data-location") || "";
        const room = btn.getAttribute("data-room") || "Chưa xếp phòng";
        const status = btn.getAttribute("data-status") || "";
        const evidence = btn.getAttribute("data-evidence") || "";
        const rating = btn.getAttribute("data-rating") || "0";
        const feedback = btn.getAttribute("data-feedback") || "";

        const setText = (elId, val) => {
          const el = document.getElementById(elId);
          if (el) el.textContent = val;
        };

        setText("dt-title", title);
        setText("dt-club", club);
        setText("dt-datetime", `${date} (${time})`);
        setText("dt-location", location);
        setText("dt-room", room);
        setText("dt-status", status);
        setText("dt-rating", Number(rating) > 0 ? `${rating}/100 — ${feedback}` : "Chưa đánh giá");

        const evLink = document.getElementById("dt-evidence-link");
        const evEmpty = document.getElementById("dt-evidence-empty");
        if (evLink && evEmpty) {
          if (evidence) {
            evLink.href = evidence;
            evLink.hidden = false;
            evEmpty.hidden = true;
          } else {
            evLink.hidden = true;
            evEmpty.hidden = false;
          }
        }

        const partLink = document.getElementById("dt-participants-link");
        if (partLink) {
          partLink.href = `MainController?action=Participants&activityID=${id}&title=${encodeURIComponent(title)}`;
        }

        const delLink = document.getElementById("dt-delete-link");
        if (delLink) {
          delLink.href = `MainController?action=DeleteActivity&activityID=${id}`;
        }

        detailModal.querySelectorAll("[data-fill-activity-id]").forEach((input) => {
          input.value = id;
        });

        const evInput = document.getElementById("dt-evidence-input");
        if (evInput) evInput.value = evidence;

        const rateInput = document.getElementById("dt-rating-input");
        if (rateInput) rateInput.value = Number(rating) > 0 ? rating : "90";

        const fbInput = document.getElementById("dt-feedback-input");
        if (fbInput) fbInput.value = feedback;

        const approveBox = document.getElementById("dt-approve-box");
        if (approveBox) {
          approveBox.hidden = status === "Đã xác nhận";
        }

        detailModal.hidden = false;
      });
    });
  }

  // Auto-hide server-rendered toast
  const serverToast = document.querySelector(".toast");
  if (serverToast) {
    window.setTimeout(() => {
      serverToast.hidden = true;
    }, 2600);
  }
})();
