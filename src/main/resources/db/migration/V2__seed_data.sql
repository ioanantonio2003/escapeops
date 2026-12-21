INSERT INTO room_storylines (synopsis, lore_author, age_rating)
VALUES
    ('Override the rogue AI controlling the orbital station before oxygen runs out.', 'Marcus Thorne', '16+');

INSERT INTO escape_rooms (name, theme, difficulty, max_players, duration_minutes, active, storyline_id)
VALUES
    (
        'Orbital Lockdown',
        'Sci-Fi Thriller',
        'HARD',
        5,
        75,
        TRUE,
        (SELECT id FROM room_storylines WHERE lore_author = 'Marcus Thorne')
    );

INSERT INTO game_masters (full_name, email, specialization)
VALUES
    ('Alex Mercer', 'alex.mercer@escapeops.io', 'Adventure & Mystery'),
    ('Diana Lin', 'diana.lin@escapeops.io', 'Sci-Fi & High Difficulty');

INSERT INTO players (username, email, phone)
VALUES
    ('andrei_p', 'andrei@example.com', '+40721000111'),
    ('maria_k', 'maria@example.com', '+40721000222'),
    ('lucas_v', 'lucas@example.com', '+40721000333');

INSERT INTO booking_sessions (team_name, scheduled_at, status, escape_room_id, game_master_id)
VALUES
    (
        'Cipher Breakers',
        TIMESTAMP '2027-01-15 18:00:00',
        'SCHEDULED',
        (SELECT id FROM escape_rooms WHERE name = 'Orbital Lockdown'),
        (SELECT id FROM game_masters WHERE email = 'alex.mercer@escapeops.io')
    );

INSERT INTO session_players (booking_session_id, player_id)
VALUES
    (
        (SELECT id FROM booking_sessions WHERE team_name = 'Cipher Breakers'),
        (SELECT id FROM players WHERE email = 'andrei@example.com')
    ),
    (
        (SELECT id FROM booking_sessions WHERE team_name = 'Cipher Breakers'),
        (SELECT id FROM players WHERE email = 'maria@example.com')
    ),
    (
        (SELECT id FROM booking_sessions WHERE team_name = 'Cipher Breakers'),
        (SELECT id FROM players WHERE email = 'lucas@example.com')
    );

INSERT INTO hint_logs (clue_text, delivered_at_minute, booking_session_id)
VALUES
    (
        'Check the inscriptions behind the AI Instructions.',
        22,
        (SELECT id FROM booking_sessions WHERE team_name = 'Cipher Breakers')
    );
