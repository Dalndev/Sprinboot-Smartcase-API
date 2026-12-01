-- @description
-- Sentencia DDL para la definición de la tabla de registro de casos (Cases).

CREATE TABLE IF NOT EXISTS "cases"(
    "case_id" VARCHAR NOT NULL,
    "case_number" INTEGER NULL,
    "title" VARCHAR NULL,
    "description" TEXT NULL,
    "created_at" TIMESTAMP NOT NULL,
    "updated_at" TIMESTAMP NULL,
    "status_id" INTEGER,
    CONSTRAINT case_pkey PRIMARY KEY ("case_id"),
    CONSTRAINT case_unique_check UNIQUE ("case_id")
);

CREATE TABLE IF NOT EXISTS "cases_status"(
    "status_id" INTEGER GENERATED ALWAYS AS IDENTITY,
    "status" VARCHAR NOT NULL,
    "description" TEXT NULL,
    CONSTRAINT status_pkey PRIMARY KEY ("status_id"),
    CONSTRAINT status_unique_check UNIQUE ("status_id")
);

CREATE TABLE IF NOT EXISTS "complaint"(
    "complaint_id" VARCHAR NOT NULL,
    "description" VARCHAR NULL,
    "created_at" TIMESTAMP NOT NULL,
    "updated_at" TIMESTAMP NOT NULL,
    CONSTRAINT complaint_pkey PRIMARY KEY ("complaint_id"),
    CONSTRAINT complaint_unique_check UNIQUE ("complaint_id")
);

CREATE TABLE IF NOT EXISTS "complaint_type"(
    "type_id" INTEGER GENERATED ALWAYS AS IDENTITY,
    "type" VARCHAR NOT NULL,
    CONSTRAINT type_pkey PRIMARY KEY ("type_id"),
    CONSTRAINT type_unique_check UNIQUE ("type_id")
);

CREATE TABLE IF NOT EXISTS "complaint_documents"(
    "document_id" VARCHAR NOT NULL,
    "url" TEXT NOT NULL,
    "created_at" TIMESTAMP NOT NULL,
    "updated_at" TIMESTAMP NULL,
    CONSTRAINT document_pkey PRIMARY KEY ("document_id"),
    CONSTRAINT document_unique_check UNIQUE ("document_id")
);

CREATE TABLE IF NOT EXISTS "complaint_comments"(
    "comment_id" BIGSERIAL NOT NULL,
    "comment" TEXT NOT NULL,
    "created_at" TIMESTAMP NOT NULL,
    "updated_at" TIMESTAMP NULL,
    CONSTRAINT comment_pkey PRIMARY KEY ("comment_id"),
    CONSTRAINT comment_unique_check UNIQUE ("comment_id")
);

CREATE TABLE IF NOT EXISTS "user"(
    "user_id" VARCHAR NOT NULL,
    "username" VARCHAR NOT NULL,
    "email" VARCHAR NOT NULL,
    "password" TEXT NOT NULL,
    "is_active" BOOLEAN DEFAULT TRUE,
    "created_at" TIMESTAMP NOT NULL,
    "updated_at" TIMESTAMP NULL,
    CONSTRAINT user_pkey PRIMARY KEY ("user_id"),
    CONSTRAINT user_unique_check UNIQUE ("user_id")
);

CREATE TABLE IF NOT EXISTS "user_profile"(
    "profile_id" BIGSERIAL NOT NULL,
    "avatar_url" TEXT NULL,
    "firstname" VARCHAR NULL,
    "lastname" VARCHAR NULL,
    CONSTRAINT profile_pkey PRIMARY KEY ("profile_id"),
    CONSTRAINT profile_unique_check UNIQUE ("profile_id")
);

CREATE TABLE IF NOT EXISTS "role"(
    "role_id" VARCHAR NOT NULL,
    "role_name" VARCHAR NOT NULL,
    "description" TEXT NULL,
    "created_at" TIMESTAMP NOT NULL,
    "updated_at" TIMESTAMP NULL,
    CONSTRAINT role_pkey PRIMARY KEY ("role_id"),
    CONSTRAINT role_unique_check UNIQUE (role_id)
);

CREATE TABLE IF NOT EXISTS "contact"(
    "contact_id" VARCHAR NOT NULL,
    "nickname" VARCHAR NOT NULL,
    "firstname" VARCHAR NULL,
    "lastname" VARCHAR NULL,
    "email" VARCHAR NULL,
    "phone" VARCHAR NULL,
    "created_at" TIMESTAMP NOT NULL,
    "updated_at" TIMESTAMP NULL,
    CONSTRAINT contact_pkey PRIMARY KEY ("contact_id"),
    CONSTRAINT contact_unique_check UNIQUE ("contact_id")
);

CREATE TABLE IF NOT EXISTS "cases_contacts"(
    "case_id" VARCHAR NOT NULL,
    "contact_id" VARCHAR NOT NULL
);