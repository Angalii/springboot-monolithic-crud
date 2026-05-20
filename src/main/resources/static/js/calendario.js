const calendar = document.getElementById("calendar")
const monthTitle = document.getElementById("month")

let date = new Date()

function renderCalendar() {

    calendar.innerHTML = ""

    const month = date.getMonth()
    const year = date.getFullYear()

    const monthNames = [
        "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
        "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"
    ]

    monthTitle.innerText = monthNames[month] + " " + year

    const daysInMonth = new Date(year, month + 1, 0).getDate()

    for (let d = 1; d <= daysInMonth; d++) {

        let dayDate = new Date(year, month, d)

        let div = document.createElement("div")
        div.className = "calendar-day"

        const today = new Date()

        if (
            d === today.getDate() &&
            month === today.getMonth() &&
            year === today.getFullYear()
        ) {
            div.classList.add("active-day")
        }
        div.innerHTML = `
<strong>${d}</strong>
<small>${dayDate.toLocaleDateString('es', { weekday: 'short' })}</small>
`
        calendar.appendChild(div)
    }

    const activeDay = document.querySelector(".active-day")

if(activeDay){
activeDay.scrollIntoView({
behavior:"instant",
inline:"center"
})
}
}
function changeMonth(step) {
    date.setMonth(date.getMonth() + step)
    renderCalendar()
}
renderCalendar()