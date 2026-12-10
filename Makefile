.PHONY: run db solve

# --build: the image copies the source code, so rebuild to run the latest changes
run:
	docker compose up --build

# Open a psql console (containers must be running)
db:
	docker compose exec database psql -U postgres -d restaurant_ordering_db

# Fix "port 5432 is already allocated" / "UnknownHostException: database":
# remove half-created project containers, stop the other DB (sf-db) holding 5432, then start again
solve:
	docker compose down
	-docker stop sf-db
	$(MAKE) run
