CREATE TABLE roles_permissions (
    role_id BIGINT REFERENCES roles(id) ON DELETE CASCADE,
    permission_id BIGINT REFERENCES permissions(id) ON DELETE CASCADE,
    PRIMARY KEY(role_id, permission_id),
    created_at TIMESTAMP NOT NULL,
	created_by VARCHAR(255) NOT NULL,
	updated_at TIMESTAMP NOT NULL,
	updated_by VARCHAR(255) NOT NULL
)