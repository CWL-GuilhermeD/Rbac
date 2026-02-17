CREATE TABLE users_roles(
    user_id BIGINT REFERENCES users(id) ON DELETE CASCADE,
    role_id BIGINT REFERENCES roles(id) ON DELETE CASCADE,
    PRIMARY KEY(user_id, role_id),
    created_at TIMESTAMP NOT NULL,
	created_by VARCHAR(255) NOT NULL,
	updated_at TIMESTAMP NOT NULL,
	updated_by VARCHAR(255) NOT NULL
)