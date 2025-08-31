CREATE TABLE orders (
  id           VARCHAR(36)     PRIMARY KEY,
  user_id      VARCHAR(36)     NOT NULL,
  coffee_type  VARCHAR(40)  NOT NULL,
  music_mood   VARCHAR(40)  NOT NULL,
  playlist_id  VARCHAR(64)  NOT NULL,
  status       VARCHAR(20)  NOT NULL DEFAULT 'PLACED',
  created_at   TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_orders_user FOREIGN KEY (user_id) REFERENCES users(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
