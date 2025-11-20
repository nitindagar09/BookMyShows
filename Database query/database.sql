CREATE DATABASE BookMyShows;

USE BookMyShows;

CREATE TABLE users(
	user_id int auto_increment PRIMARY KEY,
    name VARCHAR(20),
	email VARCHAR(30),
    phone VARCHAR(30)
);


CREATE TABLE movies(
	movie_id int auto_increment PRIMARY KEY,
    title VARCHAR(30),
    genre VARCHAR(30),
    lang VARCHAR(30), 
    duration int 
);


CREATE TABLE theaters(
	theater_id int auto_increment PRIMARY KEY,
    name VARCHAR(30),
    city VARCHAR(30)
);

CREATE TABLE shows(
	show_id int auto_increment PRIMARY KEY,
    movie_id int,
    theater_id int,
    timing varchar(30),
    avaliable_seat int,
    FOREIGN KEY (movie_id) REFERENCES movies(movie_id),
    foreign key (theater_id) references theaters(theater_id)
);


CREATE TABLE seat(
	seat_id int auto_increment primary key,
    show_id int,
    seat_number varchar(10),
    is_booked boolean default false,
    foreign key (show_id) references shows(show_id)	
);


CREATE TABLE bookings(
	booking_id int auto_increment primary key,
    user_id int,
    show_id int,
    seat_booked varchar(30),
    total_price decimal(10,2)
);


INSERT INTO users (name, email, phone) VALUES
('Ashwani kumar', 'ashwani@gmail.com', '9877566544'),
('Ayan', 'ayan@gmail.com', '9866546857'),
('Manish', 'manish@gmail.com', '9884985948');



insert into movies(title, genre, lang, duration) values 
('chhava', 'history', 'hindi', 148),
('pati patni or wo', 'romantic-comedy', 'hindi', 140),
('ironman', 'action', 'english', 180),
('Pushpa', 'Thriller', 'Telugu', 160),
('KGF', 'Action', 'Hindi', 170);


insert into theaters(name, city) values
('PVR', 'Delhi'),
('INOX', 'Agra'),
('IMAX', 'Pune'),
('Cinepolis', 'Mumbai'),
('Meeraj', 'nashik');


insert into shows(movie_id, theater_id, timing, avaliable_seat) values
(1, 1, '10:00 AM', 40),
(1, 2, '03:00 PM', 50),
(2, 3, '07:00 PM', 60),
(3, 4, '09:00 PM', 30),
(4, 5, '09:00 AM', 30),
(5, 2, '04:00 PM', 35);

alter table shows 
change avaliable_seat available_seats int;


insert into seat(show_id, seat_number, is_booked) values
(1, 'A1', False),(1, 'A2', False), (1, 'A3', False), (1, 'A4', False), (1, 'A5', False),
(2, 'B1', False),(2, 'B2', False), (2, 'B3', False), (2, 'B4', False), (2, 'B5', False),
(3, 'C1', False),(3, 'C2', False), (3, 'C3', False), (3, 'C4', False), (3, 'C5', False),
(4, 'D1', False),(4, 'D2', False), (4, 'D3', False), (4, 'D4', False), (4, 'D5', False),
(5, 'E1', False),(5, 'E2', False), (5, 'E3', False), (5, 'E4', False), (5, 'E5', False);


insert into bookings(user_id, show_id, seat_booked, total_price) values
(1, 1, 'A1,A2', 400);

update seat set is_booked=True where show_id = 1 
and seat_number in ('A1', 'A2');