.PHONY: run db

# --build: the image copies the source code, so rebuild to run the latest changes
run:
	docker compose up --build

# Open a psql console (containers must be running)
db:
	docker compose exec database psql -U postgres -d restaurant_ordering_db
