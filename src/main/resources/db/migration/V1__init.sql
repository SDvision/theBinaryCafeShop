CREATE TABLE IF NOT EXISTS schema_changelog_marker (
  id INT PRIMARY KEY AUTO_INCREMENT,
  note VARCHAR(128) NOT NULL,
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO schema_changelog_marker (note) VALUES ('flyway_initialized');
