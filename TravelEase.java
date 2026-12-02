package travelease;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import static travelease.Theme.*;

public class TravelEase extends JFrame {

    private final String[] packageNames = {
            "Baguio City Tour", "Boracay Beach Escape",
            "Palawan Island Adventure", "Cebu Heritage Tour",
            "Bohol Countryside Tour"
    };

    private final double[] packagePrices = {
            2500.00, 6500.00, 8000.00, 3500.00, 4000.00
    };

    private final String[] packageDurations = {
            "2 Days / 1 Night", "3 Days / 2 Nights", "4 Days / 3 Nights",
            "2 Days / 1 Night", "2 Days / 1 Night"
    };

    private final String[] packageHighlights = {
            "Burnham Park, Mines View and Strawberry Farm",
            "White Beach, island hopping and sunset sail",
            "Underground River, El Nido and Coron lagoons",
            "Basilica del Santo Niño and Magellan's Cross",
            "Chocolate Hills, tarsiers and Loboc River"
    };

    private final String[] bookingTypes = {"Standard", "Premium", "Group"};

    private final String[] bookingTypeLabels = {
            "Standard", "Premium (+20%)", "Group (-10%)"
    };

    private final String[] bookingTypeNotes = {
            "Regular tour package with standard inclusions.",
            "Adds a private guide and upgraded transport for a 20% surcharge.",
            "Discounted 10% rate for parties of 10 or more guests."
    };

    private final ArrayList<Booking> bookings = new ArrayList<>();

    private int nextBookingId = 1001;

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel pages = new JPanel(cardLayout);
    private final String[] pageKeys = {"dashboard", "reservation", "manage"};
    private NavButton[] navButtons;
    private JLabel statusLabel;
    private Dot statusDot;
    private javax.swing.Timer toastTimer;
    private JLabel clockLabel;

    private JLabel totalBookingsLabel;
    private JLabel totalCaptionLabel;
    private JLabel confirmedLabel;
    private JLabel pendingLabel;
    private JLabel revenueLabel;
    private JLabel[] packageInfoLabels;
    private JPanel recentPanel;

    private HintField customerField;
    private HintField contactField;
    private HintField dateField;
    private HintField guestsField;
    private JComboBox<String> packageCombo;
    private JComboBox<String> typeCombo;
    private JComboBox<String> statusCombo;
    private final JLabel sumPackage = new JLabel();
    private final JLabel sumType = new JLabel();
    private final JLabel sumPrice = new JLabel();
    private final JLabel sumGuests = new JLabel();
    private final JLabel sumSubtotal = new JLabel();
    private final JLabel sumAdjLabel = new JLabel();
    private final JLabel sumAdjValue = new JLabel();
    private final JLabel sumTotal = new JLabel();
    private final JLabel sumNote = new JLabel();

    private JTable bookingTable;
    private HintField searchField;
    private JComboBox<String> statusFilter;
    private JLabel countLabel;

    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "Customer", "Contact", "Destination", "Type",
                    "Travel Date", "Guests", "Total", "Status"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }

        @Override
        public Class<?> getColumnClass(int column) {
            switch (column) {
                case 0:
                case 6:
                    return Integer.class;
                case 7:
                    return Double.class;
                default:
                    return String.class;
            }
        }
    };

    public TravelEase() {
        setTitle("Travel Ease | Tour Reservation and Booking Management");
        setSize(1200, 780);
        setMinimumSize(new Dimension(1100, 680));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(PAGE_BG);
        setLayout(new BorderLayout());

        pages.setBackground(PAGE_BG);
        pages.add(wrapPage(createDashboardPanel()), "dashboard");
        pages.add(wrapPage(createReservationPanel()), "reservation");
        pages.add(createManagePanel(), "manage");

        add(createHeader(), BorderLayout.NORTH);
        add(createSidebar(), BorderLayout.WEST);
        add(pages, BorderLayout.CENTER);
        add(createStatusBar(), BorderLayout.SOUTH);

        refreshTable();
        updateDashboard();
        showPage("dashboard");

        bindShortcut(KeyEvent.VK_1, "dashboard");
        bindShortcut(KeyEvent.VK_2, "reservation");
        bindShortcut(KeyEvent.VK_3, "manage");
    }

    private JPanel createHeader() {
        JPanel header = new GradientPanel(NAVY, NAVY_LIGHT, 0, true);
        header.setLayout(new BorderLayout());
        header.setBorder(new EmptyBorder(12, 24, 12, 24));

        JLabel title = new JLabel("Travel Ease");
        title.setForeground(Color.WHITE);
        title.setFont(font(Font.BOLD, 20));

        JLabel subtitle = new JLabel("Tour Reservation and Booking Management");
        subtitle.setForeground(new Color(190, 205, 228));
        subtitle.setFont(font(Font.PLAIN, 12));

        JPanel texts = new JPanel();
        texts.setOpaque(false);
        texts.setLayout(new BoxLayout(texts, BoxLayout.Y_AXIS));
        texts.add(title);
        texts.add(subtitle);

        JPanel left = new JPanel(new BorderLayout(14, 0));
        left.setOpaque(false);
        left.add(new LogoMark(), BorderLayout.WEST);
        left.add(texts, BorderLayout.CENTER);

        clockLabel = new JLabel();
        clockLabel.setForeground(new Color(224, 232, 246));
        clockLabel.setFont(font(Font.PLAIN, 12));
        clockLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        updateClock();
        new javax.swing.Timer(30000, e -> updateClock()).start();

        TintPanel clockPill = new TintPanel(new Color(255, 255, 255, 28), 14, 6, 16, 6, 16);
        clockPill.setLayout(new BorderLayout());
        clockPill.add(clockLabel, BorderLayout.CENTER);
        JPanel clockWrap = new JPanel(new GridBagLayout());
        clockWrap.setOpaque(false);
        clockWrap.add(clockPill);

        header.add(left, BorderLayout.WEST);
        header.add(clockWrap, BorderLayout.EAST);
        return header;
    }

    private void updateClock() {
        LocalDateTime now = LocalDateTime.now();
        clockLabel.setText("<html><div style='text-align:right'>"
                + now.format(DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy"))
                + "<br>" + now.format(DateTimeFormatter.ofPattern("hh:mm a"))
                + "</div></html>");
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setBackground(SIDEBAR_BG);
        sidebar.setPreferredSize(new Dimension(200, 0));
        sidebar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 0, 1, LINE),
                new EmptyBorder(22, 0, 16, 0)));

        JLabel menu = new JLabel("NAVIGATION");
        menu.setFont(font(Font.BOLD, 11));
        menu.setForeground(TEXT_MUTED);
        menu.setBorder(new EmptyBorder(0, 24, 10, 0));

        navButtons = new NavButton[]{
                new NavButton("Dashboard", 5),
                new NavButton("New Reservation", 6),
                new NavButton("Manage Bookings", 0)
        };
        String[] tips = {"Overview of your bookings (Ctrl+1)",
                "Register a new customer booking (Ctrl+2)",
                "Search, update or delete bookings (Ctrl+3)"};

        JPanel navList = new JPanel(new GridLayout(0, 1, 0, 4));
        navList.setOpaque(false);
        for (int i = 0; i < navButtons.length; i++) {
            final int idx = i;
            navButtons[i].setToolTipText(tips[i]);
            navButtons[i].addActionListener(e -> showPage(pageKeys[idx]));
            navList.add(navButtons[i]);
        }

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.add(menu, BorderLayout.NORTH);
        top.add(navList, BorderLayout.CENTER);

        JLabel help = new JLabel("<html><div style='width:160px'>"
                + "<b>Keyboard shortcuts</b><br>"
                + "Ctrl+1 &nbsp;Dashboard<br>"
                + "Ctrl+2 &nbsp;New Reservation<br>"
                + "Ctrl+3 &nbsp;Manage Bookings"
                + "</div></html>");
        help.setFont(font(Font.PLAIN, 12));
        help.setForeground(TEXT_MUTED);
        help.setBorder(null);

        TintPanel helpCard = new TintPanel(new Color(235, 241, 250), 14, 12, 14, 12, 14);
        helpCard.setLayout(new BorderLayout());
        helpCard.add(help, BorderLayout.CENTER);
        JPanel helpWrap = new JPanel(new BorderLayout());
        helpWrap.setOpaque(false);
        helpWrap.setBorder(new EmptyBorder(0, 14, 0, 14));
        helpWrap.add(helpCard, BorderLayout.CENTER);

        sidebar.add(top, BorderLayout.NORTH);
        sidebar.add(helpWrap, BorderLayout.SOUTH);
        return sidebar;
    }

    private JPanel createStatusBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(Color.WHITE);
        bar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, LINE),
                new EmptyBorder(7, 22, 7, 22)));
        statusLabel = new JLabel("Ready");
        statusLabel.setFont(font(Font.BOLD, 12));
        statusLabel.setForeground(TEXT_MUTED);

        JLabel version = new JLabel("Travel Ease  |  Version 1.0");
        version.setFont(font(Font.PLAIN, 12));
        version.setForeground(TEXT_MUTED);

        statusDot = new Dot(new Color(148, 163, 184));
        JPanel statusLeft = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        statusLeft.setOpaque(false);
        statusLeft.add(statusDot);
        statusLeft.add(statusLabel);

        bar.add(statusLeft, BorderLayout.WEST);
        bar.add(version, BorderLayout.EAST);
        return bar;
    }

    private void toast(String message) {
        toast(message, GREEN);
    }

    private void toast(String message, Color color) {
        statusLabel.setForeground(color);
        statusLabel.setText(message);
        statusDot.setColor(color);
        if (toastTimer != null) toastTimer.stop();
        toastTimer = new javax.swing.Timer(5000, e -> {
            statusLabel.setForeground(TEXT_MUTED);
            statusLabel.setText("Ready");
            statusDot.setColor(new Color(148, 163, 184));
        });
        toastTimer.setRepeats(false);
        toastTimer.start();
    }

    private void showPage(String key) {
        cardLayout.show(pages, key);
        for (int i = 0; i < navButtons.length; i++) {
            navButtons[i].setActive(pageKeys[i].equals(key));
        }
        if ("reservation".equals(key)) {
            customerField.requestFocusInWindow();
        }
    }

    private void bindShortcut(int keyCode, String page) {
        String name = "go-" + page;
        JRootPane root = getRootPane();
        root.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(keyCode, InputEvent.CTRL_DOWN_MASK), name);
        root.getActionMap().put(name, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showPage(page);
            }
        });
    }

    private JScrollPane wrapPage(ScrollPage page) {
        JScrollPane scroll = new JScrollPane(page);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getViewport().setBackground(PAGE_BG);
        return scroll;
    }

    private JPanel pageTitle(String title, String subtitle) {
        JLabel t = new JLabel(title);
        t.setFont(font(Font.BOLD, 24));
        t.setForeground(TEXT);
        t.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel s = new JLabel(subtitle);
        s.setFont(font(Font.PLAIN, 13));
        s.setForeground(TEXT_MUTED);
        s.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel p = new JPanel();
        p.setOpaque(false);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.add(t);
        p.add(Box.createVerticalStrut(3));
        p.add(s);
        return p;
    }

    private JPanel cardTitle(String title, String subtitle) {
        JLabel t = new JLabel(title);
        t.setFont(font(Font.BOLD, 15));
        t.setForeground(TEXT);
        t.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel s = new JLabel(subtitle);
        s.setFont(font(Font.PLAIN, 12));
        s.setForeground(TEXT_MUTED);
        s.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel p = new JPanel();
        p.setOpaque(false);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.add(t);
        p.add(Box.createVerticalStrut(2));
        p.add(s);
        return p;
    }

    private ScrollPage createDashboardPanel() {
        ScrollPage panel = new ScrollPage(new BorderLayout(0, 20));
        panel.setBackground(PAGE_BG);
        panel.setBorder(new EmptyBorder(24, 24, 20, 24));

        AppButton newButton = new AppButton("New Reservation", ButtonStyle.LIGHT);
        newButton.setToolTipText("Create a new customer booking");
        newButton.addActionListener(e -> showPage("reservation"));
        JPanel buttonWrap = new JPanel(new GridBagLayout());
        buttonWrap.setOpaque(false);
        buttonWrap.add(newButton);

        GradientPanel banner = new GradientPanel(NAVY, ACCENT, 18, true);
        banner.setLayout(new BorderLayout());
        banner.setBorder(new EmptyBorder(22, 28, 22, 28));
        JLabel hi = new JLabel(greetingText());
        hi.setFont(font(Font.BOLD, 26));
        hi.setForeground(Color.WHITE);
        hi.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel hiSub = new JLabel("Here is an overview of your bookings.");
        hiSub.setFont(font(Font.PLAIN, 13));
        hiSub.setForeground(new Color(205, 220, 242));
        hiSub.setAlignmentX(Component.LEFT_ALIGNMENT);
        JPanel bannerText = new JPanel();
        bannerText.setOpaque(false);
        bannerText.setLayout(new BoxLayout(bannerText, BoxLayout.Y_AXIS));
        bannerText.add(hi);
        bannerText.add(Box.createVerticalStrut(4));
        bannerText.add(hiSub);
        banner.add(bannerText, BorderLayout.WEST);
        banner.add(buttonWrap, BorderLayout.EAST);

        totalBookingsLabel = new JLabel("0");
        totalCaptionLabel = new JLabel("No active bookings yet");
        confirmedLabel = new JLabel("0");
        pendingLabel = new JLabel("0");
        revenueLabel = new JLabel(peso(0));

        JPanel cards = new JPanel(new GridLayout(1, 4, 16, 0));
        cards.setOpaque(false);
        cards.add(createStatCard("Total Bookings", totalBookingsLabel, totalCaptionLabel, ACCENT, 0, ""));
        cards.add(createStatCard("Confirmed", confirmedLabel, new JLabel("Ready to travel"), GREEN, 1, ""));
        cards.add(createStatCard("Pending", pendingLabel, new JLabel("Awaiting confirmation"), AMBER, 2, ""));
        cards.add(createStatCard("Booking Value", revenueLabel, new JLabel("Excludes cancelled bookings"), NAVY, 3, PESO));

        JPanel lower = new JPanel(new GridBagLayout());
        lower.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.BOTH;
        c.weighty = 1;
        c.gridx = 0;
        c.weightx = 0.58;
        c.insets = new Insets(0, 0, 0, 10);
        lower.add(createPackagesCard(), c);
        c.gridx = 1;
        c.weightx = 0.42;
        c.insets = new Insets(0, 10, 0, 0);
        lower.add(createRecentCard(), c);

        JPanel center = new JPanel(new BorderLayout(0, 20));
        center.setOpaque(false);
        center.add(cards, BorderLayout.NORTH);
        center.add(lower, BorderLayout.CENTER);

        panel.add(banner, BorderLayout.NORTH);
        panel.add(center, BorderLayout.CENTER);
        return panel;
    }

    private String greetingText() {
        int hour = LocalTime.now().getHour();
        return hour < 12 ? "Good morning." : hour < 18 ? "Good afternoon." : "Good evening.";
    }

    private JPanel createStatCard(String title, JLabel value, JLabel caption, Color accent,
                                  int icon, String iconText) {
        CardPanel card = new CardPanel(Color.WHITE, 18);
        card.setAccent(accent);
        card.setLayout(new BorderLayout(10, 0));

        JLabel name = new JLabel(title.toUpperCase());
        name.setFont(font(Font.BOLD, 11));
        name.setForeground(TEXT_MUTED);
        name.setAlignmentX(Component.LEFT_ALIGNMENT);

        value.setFont(font(Font.BOLD, 28));
        value.setForeground(accent == NAVY ? TEXT : accent);
        value.setAlignmentX(Component.LEFT_ALIGNMENT);

        caption.setFont(font(Font.PLAIN, 12));
        caption.setForeground(TEXT_MUTED);
        caption.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel text = new JPanel();
        text.setOpaque(false);
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));
        text.add(name);
        text.add(Box.createVerticalStrut(8));
        text.add(value);
        text.add(Box.createVerticalStrut(4));
        text.add(caption);

        Color soft = tint(accent, 0.86);
        IconBadge badge = new IconBadge(icon, iconText, soft, soft, accent, 40, false);
        JPanel iconWrap = new JPanel(new BorderLayout());
        iconWrap.setOpaque(false);
        iconWrap.add(badge, BorderLayout.NORTH);

        card.add(text, BorderLayout.CENTER);
        card.add(iconWrap, BorderLayout.EAST);
        return card;
    }

    private JPanel createPackagesCard() {
        CardPanel card = new CardPanel(Color.WHITE, 20);
        card.setLayout(new BorderLayout(0, 10));
        card.add(cardTitle("Tour Packages", "Select a package to start a reservation"), BorderLayout.NORTH);

        JPanel list = new JPanel(new GridLayout(0, 1));
        list.setOpaque(false);
        packageInfoLabels = new JLabel[packageNames.length];
        for (int i = 0; i < packageNames.length; i++) {
            list.add(createPackageRow(i));
        }
        card.add(list, BorderLayout.CENTER);
        return card;
    }

    private JPanel createPackageRow(int index) {
        JPanel row = new JPanel(new BorderLayout(12, 0));
        row.setOpaque(false);
        row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, ROW_LINE),
                new EmptyBorder(6, 0, 6, 0)));
        row.setToolTipText(packageHighlights[index]);

        Color avatarColor = PALETTE[index % PALETTE.length];
        IconBadge avatar = new IconBadge(4, packageNames[index].substring(0, 1),
                shade(avatarColor, 24), shade(avatarColor, -18), Color.WHITE, 40, false);
        JPanel avatarWrap = new JPanel(new GridBagLayout());
        avatarWrap.setOpaque(false);
        avatarWrap.add(avatar);

        JLabel name = new JLabel(packageNames[index]);
        name.setFont(font(Font.BOLD, 14));
        name.setForeground(TEXT);
        name.setAlignmentX(Component.LEFT_ALIGNMENT);

        packageInfoLabels[index] = new JLabel();
        packageInfoLabels[index].setFont(font(Font.PLAIN, 12));
        packageInfoLabels[index].setForeground(TEXT_MUTED);
        packageInfoLabels[index].setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel text = new JPanel();
        text.setOpaque(false);
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));
        text.add(name);
        text.add(packageInfoLabels[index]);

        JLabel price = new JLabel(peso(packagePrices[index]) + " / guest");
        price.setFont(font(Font.BOLD, 13));
        price.setForeground(ACCENT);

        AppButton book = new AppButton("Book", ButtonStyle.SECONDARY).compact();
        book.setToolTipText("Start a reservation for " + packageNames[index]);
        book.addActionListener(e -> {
            packageCombo.setSelectedIndex(index);
            showPage("reservation");
        });

        JPanel right = new JPanel(new GridBagLayout());
        right.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.insets = new Insets(0, 0, 0, 12);
        right.add(price, c);
        c.gridx = 1;
        c.insets = new Insets(0, 0, 0, 0);
        right.add(book, c);

        row.add(avatarWrap, BorderLayout.WEST);
        row.add(text, BorderLayout.CENTER);
        row.add(right, BorderLayout.EAST);
        return row;
    }

    private JPanel createRecentCard() {
        CardPanel card = new CardPanel(Color.WHITE, 20);
        card.setLayout(new BorderLayout(0, 10));
        card.add(cardTitle("Recent Bookings", "Your five most recent reservations"), BorderLayout.NORTH);

        recentPanel = new JPanel();
        recentPanel.setOpaque(false);
        recentPanel.setLayout(new BoxLayout(recentPanel, BoxLayout.Y_AXIS));

        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setOpaque(false);
        wrap.add(recentPanel, BorderLayout.NORTH);
        card.add(wrap, BorderLayout.CENTER);
        return card;
    }

    private JPanel createRecentRow(Booking b) {
        JPanel row = new JPanel(new BorderLayout(10, 0));
        row.setOpaque(false);
        row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, ROW_LINE),
                new EmptyBorder(9, 0, 9, 0)));

        Color avatarColor = PALETTE[b.getId() % PALETTE.length];
        IconBadge avatar = new IconBadge(4, b.getCustomer().substring(0, 1).toUpperCase(),
                shade(avatarColor, 24), shade(avatarColor, -18), Color.WHITE, 34, true);
        JPanel avatarWrap = new JPanel(new GridBagLayout());
        avatarWrap.setOpaque(false);
        avatarWrap.add(avatar);

        JLabel name = new JLabel(b.getCustomer());
        name.setFont(font(Font.BOLD, 13));
        name.setForeground(TEXT);
        name.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel info = new JLabel(b.getDestination() + "  |  " + b.getTypeName());
        info.setFont(font(Font.PLAIN, 12));
        info.setForeground(TEXT_MUTED);
        info.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel text = new JPanel();
        text.setOpaque(false);
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));
        text.add(name);
        text.add(info);

        JPanel right = new JPanel(new GridBagLayout());
        right.setOpaque(false);
        right.add(new Pill(b.getStatus(), statusBackground(b.getStatus()), statusForeground(b.getStatus())));

        row.add(avatarWrap, BorderLayout.WEST);
        row.add(text, BorderLayout.CENTER);
        row.add(right, BorderLayout.EAST);
        return row;
    }

    private ScrollPage createReservationPanel() {
        ScrollPage page = new ScrollPage(new BorderLayout(0, 20));
        page.setBackground(PAGE_BG);
        page.setBorder(new EmptyBorder(24, 24, 20, 24));

        customerField = new HintField("e.g. Juan Dela Cruz", 18);
        contactField = new HintField("e.g. 0917 123 4567", 18);
        dateField = new HintField("YYYY-MM-DD", 18);
        dateField.setText(LocalDate.now().plusDays(7).toString());
        guestsField = new HintField("e.g. 4", 18);
        guestsField.setText("1");
        packageCombo = new JComboBox<>(packageNames);
        typeCombo = new JComboBox<>(bookingTypeLabels);
        statusCombo = new JComboBox<>(new String[]{"Pending", "Confirmed"});
        for (JComponent comp : new JComponent[]{customerField, contactField, dateField,
                guestsField, packageCombo, typeCombo, statusCombo}) {
            styleInput(comp);
        }

        CardPanel form = new CardPanel(Color.WHITE, 24);
        form.setLayout(new GridBagLayout());

        addSection(form, "Customer Information", 0);
        addField(form, "Customer Name *", customerField, 0, 1);
        addField(form, "Contact Number *", contactField, 1, 1);

        addSection(form, "Tour Details", 2);
        addField(form, "Tour Package", packageCombo, 0, 3);
        addField(form, "Booking Type", typeCombo, 1, 3);
        dateField.setToolTipText("Use the format YYYY-MM-DD, for example 2026-12-25");
        addField(form, "Travel Date *", dateField, 0, 4);
        addField(form, "Number of Guests *", guestsField, 1, 4);

        addSection(form, "Booking Status", 5);
        addField(form, "Initial Status", statusCombo, 0, 6);

        AppButton saveButton = new AppButton("Save Reservation", ButtonStyle.PRIMARY);
        saveButton.setToolTipText("Validate and save this booking");
        AppButton clearButton = new AppButton("Clear Form", ButtonStyle.SECONDARY);
        clearButton.setToolTipText("Reset all fields");
        saveButton.addActionListener(e -> saveReservation());
        clearButton.addActionListener(e -> clearForm());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        buttons.setOpaque(false);
        buttons.add(clearButton);
        buttons.add(Box.createHorizontalStrut(10));
        buttons.add(saveButton);

        GridBagConstraints bc = new GridBagConstraints();
        bc.gridx = 0;
        bc.gridy = 7;
        bc.gridwidth = 2;
        bc.weightx = 1;
        bc.fill = GridBagConstraints.HORIZONTAL;
        bc.anchor = GridBagConstraints.EAST;
        bc.insets = new Insets(8, 0, 0, 0);
        form.add(buttons, bc);

        GridBagConstraints filler = new GridBagConstraints();
        filler.gridx = 0;
        filler.gridy = 8;
        filler.gridwidth = 2;
        filler.weighty = 1;
        JPanel spacer = new JPanel();
        spacer.setOpaque(false);
        form.add(spacer, filler);

        JPanel body = new JPanel(new GridBagLayout());
        body.setOpaque(false);
        GridBagConstraints pc = new GridBagConstraints();
        pc.fill = GridBagConstraints.BOTH;
        pc.weighty = 1;
        pc.gridx = 0;
        pc.weightx = 0.6;
        pc.insets = new Insets(0, 0, 0, 10);
        body.add(form, pc);
        pc.gridx = 1;
        pc.weightx = 0.4;
        pc.insets = new Insets(0, 10, 0, 0);
        body.add(createSummaryCard(), pc);

        page.add(pageTitle("New Reservation", "Enter the customer and tour details to create a booking."),
                BorderLayout.NORTH);
        page.add(body, BorderLayout.CENTER);

        packageCombo.addActionListener(e -> updateSummary());
        typeCombo.addActionListener(e -> updateSummary());
        dateField.getDocument().addDocumentListener(new DocChange(this::updateSummary));
        guestsField.getDocument().addDocumentListener(new DocChange(this::updateSummary));
        updateSummary();
        return page;
    }

    private void addSection(JPanel form, String title, int row) {
        JLabel label = new JLabel(title);
        label.setFont(font(Font.BOLD, 14));
        label.setForeground(ACCENT);
        label.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, ROW_LINE),
                new EmptyBorder(0, 0, 8, 0)));
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = row;
        c.gridwidth = 2;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(row == 0 ? 0 : 4, 0, 12, 0);
        form.add(label, c);
    }

    private void addField(JPanel form, String label, JComponent field, int col, int row) {
        JPanel box = new JPanel(new BorderLayout(0, 5));
        box.setOpaque(false);
        JLabel l = new JLabel(label);
        l.setFont(font(Font.BOLD, 12));
        l.setForeground(TEXT);
        box.add(l, BorderLayout.NORTH);
        box.add(field, BorderLayout.CENTER);

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = col;
        c.gridy = row;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.anchor = GridBagConstraints.NORTHWEST;
        c.insets = new Insets(0, col == 1 ? 8 : 0, 16, col == 0 ? 8 : 0);
        form.add(box, c);
    }

    private void styleInput(JComponent comp) {
        comp.setFont(font(Font.PLAIN, 13));
        if (comp instanceof JComboBox) {
            comp.setBackground(Color.WHITE);
        }
        comp.setPreferredSize(new Dimension(comp.getPreferredSize().width, 38));
    }

    private JPanel createSummaryCard() {
        CardPanel card = new CardPanel(Color.WHITE, 24);
        card.setAccent(ACCENT);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel tag = new JLabel("PRICE SUMMARY");
        tag.setFont(font(Font.BOLD, 11));
        tag.setForeground(TEXT_MUTED);
        tag.setAlignmentX(Component.LEFT_ALIGNMENT);

        sumPackage.setFont(font(Font.BOLD, 19));
        sumPackage.setForeground(TEXT);
        sumPackage.setAlignmentX(Component.LEFT_ALIGNMENT);

        sumType.setFont(font(Font.PLAIN, 13));
        sumType.setForeground(ACCENT);
        sumType.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel totalTag = new JLabel("Total amount");
        totalTag.setFont(font(Font.BOLD, 13));
        totalTag.setForeground(TEXT_MUTED);
        totalTag.setAlignmentX(Component.LEFT_ALIGNMENT);

        sumTotal.setFont(font(Font.BOLD, 34));
        sumTotal.setForeground(ACCENT);
        sumTotal.setAlignmentX(Component.LEFT_ALIGNMENT);

        sumNote.setFont(font(Font.PLAIN, 12));
        sumNote.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel priceLabel = new JLabel("Price per guest");
        JLabel guestsLabel = new JLabel("Number of guests");
        JLabel subtotalLabel = new JLabel("Subtotal");

        card.add(tag);
        card.add(Box.createVerticalStrut(10));
        card.add(sumPackage);
        card.add(Box.createVerticalStrut(2));
        card.add(sumType);
        card.add(Box.createVerticalStrut(16));
        card.add(divider());
        card.add(summaryRow(priceLabel, sumPrice));
        card.add(summaryRow(guestsLabel, sumGuests));
        card.add(summaryRow(subtotalLabel, sumSubtotal));
        card.add(summaryRow(sumAdjLabel, sumAdjValue));
        card.add(divider());
        card.add(Box.createVerticalStrut(16));

        TintPanel totalBox = new TintPanel(new Color(237, 242, 251), 14, 14, 16, 14, 16);
        totalBox.setLayout(new BoxLayout(totalBox, BoxLayout.Y_AXIS));
        totalBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        totalBox.add(totalTag);
        totalBox.add(Box.createVerticalStrut(2));
        totalBox.add(sumTotal);
        card.add(totalBox);
        card.add(Box.createVerticalStrut(14));
        card.add(sumNote);
        card.add(Box.createVerticalGlue());
        return card;
    }

    private JPanel summaryRow(JLabel label, JLabel value) {
        label.setFont(font(Font.PLAIN, 13));
        label.setForeground(TEXT_MUTED);
        value.setFont(font(Font.BOLD, 13));
        value.setForeground(TEXT);

        JPanel row = new JPanel(new BorderLayout());
        row.setOpaque(false);
        row.setBorder(new EmptyBorder(8, 0, 8, 0));
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.add(label, BorderLayout.WEST);
        row.add(value, BorderLayout.EAST);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, row.getPreferredSize().height));
        return row;
    }

    private JPanel divider() {
        JPanel line = new JPanel();
        line.setBackground(LINE);
        line.setPreferredSize(new Dimension(1, 1));
        line.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        line.setAlignmentX(Component.LEFT_ALIGNMENT);
        return line;
    }

    private void setNote(String text, Color color) {
        sumNote.setForeground(color);
        sumNote.setText("<html><div style='width:290px'>" + esc(text) + "</div></html>");
    }

    private void updateSummary() {
        int packageIndex = packageCombo.getSelectedIndex();
        int typeIndex = typeCombo.getSelectedIndex();
        if (packageIndex < 0 || typeIndex < 0) return;

        sumPackage.setText(packageNames[packageIndex]);
        sumType.setText(bookingTypes[typeIndex] + " booking");
        sumPrice.setText(peso(packagePrices[packageIndex]));

        try {
            int guests = Integer.parseInt(guestsField.getText().trim());
            LocalDate date = LocalDate.parse(dateField.getText().trim());
            Booking preview = createBooking(0, "Preview", "0000000", packageIndex,
                    typeIndex, date, guests, "Pending");

            double adjustment = preview.getAdjustment();
            sumGuests.setText(guests + (guests == 1 ? " guest" : " guests"));
            sumSubtotal.setText(peso(preview.getSubtotal()));
            sumAdjLabel.setText(preview.getAdjustmentLabel());
            String sign = adjustment > 0 ? "+" : adjustment < 0 ? "-" : "";
            sumAdjValue.setText(sign + peso(Math.abs(adjustment)));
            sumTotal.setText(peso(preview.getTotalPrice()));
            setNote(bookingTypeNotes[typeIndex], TEXT_MUTED);
        } catch (NumberFormatException ex) {
            showSummaryPlaceholder("Enter the number of guests as a whole number.");
        } catch (DateTimeParseException ex) {
            showSummaryPlaceholder("Enter the travel date in YYYY-MM-DD format.");
        } catch (InvalidBookingException ex) {
            showSummaryPlaceholder(ex.getMessage());
        }
    }

    private void showSummaryPlaceholder(String message) {
        sumGuests.setText("-");
        sumSubtotal.setText("-");
        sumAdjLabel.setText("Adjustment");
        sumAdjValue.setText("-");
        sumTotal.setText("-");
        setNote(message, RED);
    }

    private Booking createBooking(int id, String customer, String contact, int packageIndex,
                                  int typeIndex, LocalDate date, int guests, String status)
            throws InvalidBookingException {
        String destination = packageNames[packageIndex];
        double price = packagePrices[packageIndex];

        switch (bookingTypes[typeIndex]) {
            case "Premium":
                return new PremiumBooking(id, customer, contact, destination, date, guests, price, status);
            case "Group":
                return new GroupBooking(id, customer, contact, destination, date, guests, price, status);
            default:
                return new TourBooking(id, customer, contact, destination, date, guests, price, status);
        }
    }

    private int nextAvailableId() {
        int id = nextBookingId;
        while (findBookingById(id) != null) {
            id++;
        }
        return id;
    }

    private Booking findBookingById(int id) {
        for (Booking booking : bookings) {
            if (booking.getId() == id) {
                return booking;
            }
        }
        return null;
    }

    private void saveReservation() {
        try {
            String customer = customerField.getText().trim();
            String contact = contactField.getText().trim();
            int guests = Integer.parseInt(guestsField.getText().trim());
            LocalDate travelDate = LocalDate.parse(dateField.getText().trim());

            Booking booking = createBooking(nextAvailableId(), customer, contact,
                    packageCombo.getSelectedIndex(), typeCombo.getSelectedIndex(),
                    travelDate, guests, (String) statusCombo.getSelectedItem());

            bookings.add(booking);
            nextBookingId = booking.getId() + 1;

            clearForm();
            searchField.setText("");
            statusFilter.setSelectedIndex(0);
            refreshTable();
            updateDashboard();
            showPage("manage");
            selectBookingRow(booking.getId());
            toast("Reservation #" + booking.getId() + " saved for " + booking.getCustomer() + ".");

        } catch (NumberFormatException ex) {
            showError("The number of guests must be a whole number (for example, 4).", guestsField);
        } catch (DateTimeParseException ex) {
            showError("The travel date must use the format YYYY-MM-DD (for example, 2026-12-25).", dateField);
        } catch (InvalidBookingException ex) {
            showError(ex.getMessage(), fieldFor(ex.getField()));
        } finally {
            updateSummary();
        }
    }

    private JComponent fieldFor(String field) {
        switch (field) {
            case "customer": return customerField;
            case "contact": return contactField;
            case "date": return dateField;
            case "guests": return guestsField;
            default: return null;
        }
    }

    private void clearForm() {
        customerField.setText("");
        contactField.setText("");
        dateField.setText(LocalDate.now().plusDays(7).toString());
        guestsField.setText("1");
        packageCombo.setSelectedIndex(0);
        typeCombo.setSelectedIndex(0);
        statusCombo.setSelectedIndex(0);
        customerField.requestFocusInWindow();
        updateSummary();
    }

    private void showError(String message, JComponent focusTarget) {
        JOptionPane.showMessageDialog(this, message, "Please check your input",
                JOptionPane.WARNING_MESSAGE);
        if (focusTarget != null) {
            focusTarget.requestFocusInWindow();
        }
    }

    private JPanel createManagePanel() {
        JPanel page = new ScrollPage(new BorderLayout(0, 20));
        page.setBackground(PAGE_BG);
        page.setBorder(new EmptyBorder(24, 24, 20, 24));

        CardPanel card = new CardPanel(Color.WHITE, 16);
        card.setLayout(new BorderLayout(0, 14));

        searchField = new HintField("Search by ID, customer, destination, type or status", 28);
        statusFilter = new JComboBox<>(new String[]{ALL_STATUSES, "Pending", "Confirmed", "Cancelled"});
        styleInput(searchField);
        styleInput(statusFilter);
        AppButton resetButton = new AppButton("Reset", ButtonStyle.SECONDARY).compact();
        resetButton.setToolTipText("Clear the search and filter");
        countLabel = new JLabel();
        countLabel.setFont(font(Font.PLAIN, 12));
        countLabel.setForeground(TEXT_MUTED);

        JPanel filters = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        filters.setOpaque(false);
        filters.add(searchField);
        filters.add(Box.createHorizontalStrut(10));
        filters.add(statusFilter);
        filters.add(Box.createHorizontalStrut(10));
        filters.add(resetButton);

        JPanel filterBar = new JPanel(new BorderLayout());
        filterBar.setOpaque(false);
        filterBar.add(filters, BorderLayout.WEST);
        filterBar.add(countLabel, BorderLayout.EAST);

        bookingTable = new JTable(tableModel) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (getRowCount() == 0) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                            RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                    g2.setFont(font(Font.PLAIN, 14));
                    g2.setColor(TEXT_MUTED);
                    String msg = bookings.isEmpty()
                            ? "No bookings yet. Open New Reservation to add the first one."
                            : "No bookings match your search.";
                    FontMetrics fm = g2.getFontMetrics();
                    g2.drawString(msg, (getWidth() - fm.stringWidth(msg)) / 2, getHeight() / 2);
                    g2.dispose();
                }
            }
        };
        styleTable();

        JScrollPane scrollPane = new JScrollPane(bookingTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(LINE));
        scrollPane.getViewport().setBackground(Color.WHITE);

        AppButton viewButton = new AppButton("View Details", ButtonStyle.SECONDARY);
        AppButton updateButton = new AppButton("Update Status", ButtonStyle.PRIMARY);
        AppButton deleteButton = new AppButton("Delete Booking", ButtonStyle.DANGER);
        viewButton.setToolTipText("Show every detail of the selected booking");
        updateButton.setToolTipText("Change the status to Pending, Confirmed or Cancelled");
        deleteButton.setToolTipText("Permanently remove the selected booking");

        JLabel tip = new JLabel("Select a booking in the table, then choose an action. Double-click a row for details.");
        tip.setFont(font(Font.PLAIN, 12));
        tip.setForeground(TEXT_MUTED);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        buttons.setOpaque(false);
        buttons.add(viewButton);
        buttons.add(Box.createHorizontalStrut(10));
        buttons.add(updateButton);
        buttons.add(Box.createHorizontalStrut(10));
        buttons.add(deleteButton);

        JPanel actions = new JPanel(new BorderLayout());
        actions.setOpaque(false);
        actions.add(tip, BorderLayout.WEST);
        actions.add(buttons, BorderLayout.EAST);

        searchField.getDocument().addDocumentListener(new DocChange(this::applyFilter));
        statusFilter.addActionListener(e -> applyFilter());
        resetButton.addActionListener(e -> {
            searchField.setText("");
            statusFilter.setSelectedIndex(0);
            applyFilter();
        });
        viewButton.addActionListener(e -> showDetails());
        updateButton.addActionListener(e -> updateBookingStatus());
        deleteButton.addActionListener(e -> deleteBooking());
        bookingTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && bookingTable.getSelectedRow() != -1) {
                    showDetails();
                }
            }
        });

        card.add(filterBar, BorderLayout.NORTH);
        card.add(scrollPane, BorderLayout.CENTER);
        card.add(actions, BorderLayout.SOUTH);

        page.add(pageTitle("Manage Bookings", "Search, review and update customer reservations."),
                BorderLayout.NORTH);
        page.add(card, BorderLayout.CENTER);
        return page;
    }

    private void styleTable() {
        bookingTable.setRowHeight(40);
        bookingTable.setFont(font(Font.PLAIN, 13));
        bookingTable.setShowGrid(false);
        bookingTable.setIntercellSpacing(new Dimension(0, 0));
        bookingTable.setFillsViewportHeight(true);
        bookingTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        bookingTable.setAutoCreateRowSorter(true);
        bookingTable.setSelectionBackground(SELECT_BG);
        bookingTable.setSelectionForeground(TEXT);

        JTableHeader header = bookingTable.getTableHeader();
        header.setReorderingAllowed(false);
        header.setPreferredSize(new Dimension(0, 40));
        header.setDefaultRenderer(new HeaderRenderer());

        int[] widths = {52, 118, 104, 192, 70, 92, 56, 98, 98};
        for (int i = 0; i < widths.length; i++) {
            bookingTable.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
            bookingTable.getColumnModel().getColumn(i)
                    .setCellRenderer(i == 8 ? new StatusRenderer() : new CellRenderer());
        }
    }

    private void refreshTable() {
        applyFilter();
    }

    private void applyFilter() {
        String keyword = searchField.getText().trim().toLowerCase();
        String status = (String) statusFilter.getSelectedItem();

        tableModel.setRowCount(0);
        int shown = 0;
        for (Booking booking : bookings) {
            boolean statusMatch = ALL_STATUSES.equals(status) || booking.getStatus().equals(status);
            boolean keywordMatch = keyword.isEmpty()
                    || String.valueOf(booking.getId()).contains(keyword)
                    || booking.getCustomer().toLowerCase().contains(keyword)
                    || booking.getContact().toLowerCase().contains(keyword)
                    || booking.getDestination().toLowerCase().contains(keyword)
                    || booking.getTypeName().toLowerCase().contains(keyword)
                    || booking.getStatus().toLowerCase().contains(keyword);
            if (statusMatch && keywordMatch) {
                addBookingToTable(booking);
                shown++;
            }
        }
        countLabel.setText("Showing " + shown + " of " + bookings.size()
                + (bookings.size() == 1 ? " booking" : " bookings"));
    }

    private void addBookingToTable(Booking booking) {
        tableModel.addRow(new Object[]{
                booking.getId(), booking.getCustomer(), booking.getContact(),
                booking.getDestination(), booking.getTypeName(),
                booking.getTravelDate().toString(), booking.getGuests(),
                booking.getTotalPrice(), booking.getStatus()
        });
    }

    private void selectBookingRow(int bookingId) {
        for (int viewRow = 0; viewRow < bookingTable.getRowCount(); viewRow++) {
            int modelRow = bookingTable.convertRowIndexToModel(viewRow);
            if ((Integer) tableModel.getValueAt(modelRow, 0) == bookingId) {
                bookingTable.setRowSelectionInterval(viewRow, viewRow);
                bookingTable.scrollRectToVisible(bookingTable.getCellRect(viewRow, 0, true));
                return;
            }
        }
    }

    private Booking getSelectedBooking() {
        int selectedRow = bookingTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a booking from the table first.",
                    "No Selection", JOptionPane.INFORMATION_MESSAGE);
            return null;
        }

        int modelRow = bookingTable.convertRowIndexToModel(selectedRow);
        int bookingId = (Integer) tableModel.getValueAt(modelRow, 0);
        return findBookingById(bookingId);
    }

    private void showDetails() {
        Booking b = getSelectedBooking();
        if (b == null) return;

        char code = b.getTypeCode();
        String reference = "TE-" + code + b.getId();

        String html = "<html><body style='width:300px'>"
                + "<h2 style='margin:0 0 8px 0'>Booking " + reference + "</h2>"
                + "<table cellpadding='3'>"
                + detailRow("Customer", esc(b.getCustomer()))
                + detailRow("Contact", esc(b.getContact()))
                + detailRow("Destination", esc(b.getDestination()))
                + detailRow("Booking type", b.getTypeName())
                + detailRow("Travel date", b.getTravelDate().toString())
                + detailRow("Guests", String.valueOf(b.getGuests()))
                + detailRow("Subtotal", peso(b.getSubtotal()))
                + detailRow(b.getAdjustmentLabel(), peso(b.getAdjustment()))
                + detailRow("Total price", peso(b.getTotalPrice()))
                + detailRow("Status", b.getStatus())
                + "</table></body></html>";
        JOptionPane.showMessageDialog(this, html, "Booking Details", JOptionPane.PLAIN_MESSAGE);
    }

    private String detailRow(String label, String value) {
        return "<tr><td><font color='#64708A'>" + label + "</font></td><td><b>" + value + "</b></td></tr>";
    }

    private void updateBookingStatus() {
        Booking booking = getSelectedBooking();
        if (booking == null) return;

        String selected = (String) JOptionPane.showInputDialog(
                this, "Select the new status for booking #" + booking.getId() + ":",
                "Update Booking Status", JOptionPane.PLAIN_MESSAGE, null,
                Booking.STATUSES, booking.getStatus());

        if (selected != null) {
            try {
                booking.setStatus(selected);
                refreshTable();
                updateDashboard();
                selectBookingRow(booking.getId());
                toast("Booking #" + booking.getId() + " is now " + selected + ".", ACCENT);
            } catch (InvalidBookingException ex) {
                showError(ex.getMessage(), null);
            }
        }
    }

    private void deleteBooking() {
        Booking booking = getSelectedBooking();
        if (booking == null) return;

        int answer = JOptionPane.showConfirmDialog(this,
                "Delete booking #" + booking.getId() + " for " + booking.getCustomer() + "?\nThis cannot be undone.",
                "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (answer == JOptionPane.YES_OPTION) {
            bookings.remove(booking);
            refreshTable();
            updateDashboard();
            toast("Booking #" + booking.getId() + " was deleted.", RED);
        }
    }

    private void updateDashboard() {
        if (totalBookingsLabel == null) return;

        int confirmed = 0;
        int pending = 0;
        int activeCount = 0;
        int totalGuests = 0;
        double totalValue = 0.0;
        int[] perPackage = new int[packageNames.length];

        for (Booking booking : bookings) {
            switch (booking.getStatus()) {
                case "Confirmed":
                    confirmed++;
                    break;
                case "Pending":
                    pending++;
                    break;
                default:
                    break;
            }

            if (booking.isActive()) {
                totalValue += booking.getTotalPrice();
                totalGuests += booking.getGuests();
                activeCount++;
                for (int i = 0; i < packageNames.length; i++) {
                    if (packageNames[i].equals(booking.getDestination())) {
                        perPackage[i]++;
                    }
                }
            }
        }

        double averageParty = activeCount > 0 ? (double) totalGuests / activeCount : 0.0;

        totalBookingsLabel.setText(String.valueOf(bookings.size()));
        totalCaptionLabel.setText(activeCount > 0
                ? String.format("Average party size: %.1f guests", averageParty)
                : "No active bookings yet");
        confirmedLabel.setText(String.valueOf(confirmed));
        pendingLabel.setText(String.valueOf(pending));
        revenueLabel.setText(peso(totalValue));

        for (int i = 0; i < packageNames.length; i++) {
            packageInfoLabels[i].setText(packageDurations[i] + "   |   "
                    + perPackage[i] + (perPackage[i] == 1 ? " booking" : " bookings"));
        }

        recentPanel.removeAll();
        if (bookings.isEmpty()) {
            JLabel empty = new JLabel("<html>No bookings yet.<br>New reservations will appear here.</html>");
            empty.setFont(font(Font.PLAIN, 13));
            empty.setForeground(TEXT_MUTED);
            empty.setBorder(new EmptyBorder(14, 0, 0, 0));
            recentPanel.add(empty);
        } else {
            for (int i = bookings.size() - 1; i >= Math.max(0, bookings.size() - 5); i--) {
                recentPanel.add(createRecentRow(bookings.get(i)));
            }
        }
        recentPanel.revalidate();
        recentPanel.repaint();

        if (navButtons != null) {
            navButtons[2].setBadge(bookings.isEmpty() ? "" : String.valueOf(bookings.size()));
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
            }
            UIManager.put("OptionPane.messageFont", font(Font.PLAIN, 13));
            UIManager.put("OptionPane.buttonFont", font(Font.PLAIN, 13));
            UIManager.put("ToolTip.font", font(Font.PLAIN, 12));
            new TravelEase().setVisible(true);
        });
    }
}
