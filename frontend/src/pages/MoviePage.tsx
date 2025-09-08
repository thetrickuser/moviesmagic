import { useEffect, useState } from "react";
import { Card, Container, Row, Col, Button } from "react-bootstrap";
import { useNavigate, useParams } from "react-router-dom";
import { useGetMovieByIdQuery } from "../api/movieApi";
import { useDispatch } from "react-redux";
import { setCurrentMovie } from "../store/bookingSlice";
import {skipToken} from "@reduxjs/toolkit/query";

const basicImagePath = "https://image.tmdb.org/t/p/w500";

type Duration = {
    h: number;
    m: number;
};

const MoviePage: React.FC = () => {
    const { id } = useParams<{ id: string }>();
    const navigate = useNavigate();
    const [duration, setDuration] = useState<Duration | null>(null);
    const dispatch = useDispatch();

    const { data: movie } = useGetMovieByIdQuery(id ? parseInt(id) : skipToken);

    useEffect(() => {
        if (movie?.runtimeMinutes) {
            const hours = Math.floor(movie.runtimeMinutes / 60);
            const minutes = movie.runtimeMinutes % 60;
            setDuration({ h: hours, m: minutes });
        }
    }, [movie]);

    const handleBookTicket = () => {
        if (movie) {
            dispatch(setCurrentMovie(movie));
            navigate("/booking");
        }
    };

    if (!movie) {
        return <p>Loading Movie...</p>;
    }

    return (
        <Container className="hero-container">
            <Row>
                <Col md={4} lg={3} className="mb-4">
                    <Card>
                        <Card.Img
                            src={`${basicImagePath}${movie.posterUrl}`}
                            alt={movie.title}
                        />
                        <Card.Body>
                            <Card.Title>{movie.title}</Card.Title>
                            {movie.tagline && <Card.Subtitle>{movie.tagline}</Card.Subtitle>}
                        </Card.Body>
                    </Card>
                </Col>
                <Col md={8} lg={6} className="mb-4">
                    <Card>
                        <Card.Body>
                            <h1>{movie.title}</h1>
                            <Card.Text>{movie.overview}</Card.Text>
                            <p>
                                {duration && (
                                    <span>
                    {duration.h} hour {duration.m} mins
                  </span>
                                )}
                                {" | "}
                                {movie.genres.map((genre) => genre).join(", ")}
                                {" | "}
                                <span>{movie.releaseDate}</span>
                            </p>
                        </Card.Body>
                        <Button variant="info" size="lg" onClick={handleBookTicket}>
                            Book Ticket
                        </Button>
                    </Card>
                </Col>
            </Row>
        </Container>
    );
};

export default MoviePage;
