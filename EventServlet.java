package lab13.servlet;

import lab13.Event;
import lab13.EventService;
import lab13.EventDAOImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@WebServlet("/events")
public class EventServlet extends HttpServlet {
    private EventService service;
    // Лічильник ID — безпечна генерація унікальних ID (не залежить від розміру списку)
    private final AtomicInteger idCounter = new AtomicInteger(0);

    @Override
    public void init() {
        service = new EventService(new EventDAOImpl());
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if (action == null) {
            listEvents(request, response);
        } else if ("edit".equals(action)) {
            showEditForm(request, response);
        } else if ("delete".equals(action)) {
            deleteEvent(request, response);
        } else {
            listEvents(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("insert".equals(action)) {
            insertEvent(request, response);
        } else if ("update".equals(action)) {
            updateEvent(request, response);
        } else {
            response.sendRedirect("events");
        }
    }

    private void listEvents(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Event> events = service.getEvents();
        request.setAttribute("events", events);
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idParam = request.getParameter("id");
        // Якщо id не передано — відкриваємо порожню форму для додавання
        if (idParam != null && !idParam.isEmpty()) {
            int id = Integer.parseInt(idParam);
            Event event = service.getEvents().stream()
                    .filter(e -> e.getId() == id)
                    .findFirst().orElse(null);
            request.setAttribute("event", event);
        }
        // event == null → форма додавання; event != null → форма редагування
        request.getRequestDispatcher("form.jsp").forward(request, response);
    }

    private void insertEvent(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        // Використовуємо AtomicInteger для надійної генерації унікального ID
        int id = idCounter.incrementAndGet();
        String name = request.getParameter("name");
        String place = request.getParameter("place");
        LocalDate date = LocalDate.parse(request.getParameter("date"));
        service.addEvent(new Event(id, name, place, date));
        response.sendRedirect("events");
    }

    private void updateEvent(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String place = request.getParameter("place");
        LocalDate date = LocalDate.parse(request.getParameter("date"));
        service.updateEvent(new Event(id, name, place, date));
        response.sendRedirect("events");
    }

    private void deleteEvent(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Event ev = service.getEvents().stream()
                .filter(e -> e.getId() == id)
                .findFirst().orElse(null);
        if (ev != null) service.deleteEvent(ev);
        response.sendRedirect("events");
    }
}