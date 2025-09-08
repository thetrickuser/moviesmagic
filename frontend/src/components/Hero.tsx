import { Card, Container, Row, Col } from "react-bootstrap";
import { Link } from "react-router-dom";
import "./Hero.css";
import {useGetNowPlayingMoviesQuery, Movie, PagedResponse} from "../api/movieApi";

const basicImagePath = "https://image.tmdb.org/t/p/w500/"

const Hero = () => {
  const { data: moviesData, error, isLoading } = useGetNowPlayingMoviesQuery();
  return (
    <Container className="hero-container">
      <Row>
        {isLoading && <p>Loading Movies</p>}
        {error && <p>Error loading movies</p>}
        {moviesData?.results?.map((movie) => (
          <Col key={movie.id} md={4} lg={3} className="mb-4">
            <Link to={`/movie/${movie.externalId}`} className="card-link">
              <Card>
                <Card.Img variant="top" src={`${basicImagePath}${movie.posterUrl}`} alt={movie.title} />
                <Card.Body>
                  <Card.Title>{movie.title}</Card.Title>
                </Card.Body>
              </Card>
            </Link>
          </Col>
        ))}
      </Row>
    </Container>
  );
};

export default Hero;
