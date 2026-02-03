-- Create database if not exists
CREATE DATABASE IF NOT EXISTS movie_rental_db;
USE movie_rental_db;

-- Movies table will be created automatically by Hibernate
-- This script is for reference only

-- Sample data insertion queries (Optional - run after application starts)

-- Insert sample movies
INSERT INTO movie (title, genre, director, release_date, total_copies, available_copies, description) VALUES
('The Shawshank Redemption', 'Drama', 'Frank Darabont', '1994-09-23', 5, 5, 'Two imprisoned men bond over a number of years, finding solace and eventual redemption through acts of common decency.'),
('The Godfather', 'Crime', 'Francis Ford Coppola', '1972-03-24', 4, 4, 'The aging patriarch of an organized crime dynasty transfers control of his clandestine empire to his reluctant son.'),
('The Dark Knight', 'Action', 'Christopher Nolan', '2008-07-18', 6, 6, 'When the menace known as the Joker wreaks havoc and chaos on the people of Gotham, Batman must accept one of the greatest psychological and physical tests.'),
('Inception', 'Sci-Fi', 'Christopher Nolan', '2010-07-16', 3, 3, 'A thief who steals corporate secrets through the use of dream-sharing technology is given the inverse task of planting an idea.'),
('Forrest Gump', 'Drama', 'Robert Zemeckis', '1994-07-06', 5, 5, 'The presidencies of Kennedy and Johnson, the Vietnam War, and other historical events unfold from the perspective of an Alabama man.');

-- Note: Rentals will be created through the API endpoints