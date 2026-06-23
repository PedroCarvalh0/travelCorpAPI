DROP TABLE IF EXISTS travels CASCADE;

-- Criação da tabela e colunas
CREATE TABLE travels (
    id                BIGSERIAL    PRIMARY KEY,
    collaborator_name VARCHAR(255) NOT NULL,
    destination       VARCHAR(255) NOT NULL,
    start_date        DATE         NOT NULL,
    return_date       DATE         NOT NULL,
    reason            TEXT         NOT NULL,
    status            VARCHAR(20)  NOT NULL DEFAULT 'PLANEJADA'
                          CHECK (status IN ('PLANEJADA', 'EM_ANDAMENTO', 'CONCLUIDA'))
);

-- Inserção de dados de exemplo
INSERT INTO travels (collaborator_name, destination, start_date, return_date, reason, status) VALUES
    ('Luiz Gustavo Massing',   'Tel-Aviv',              '2026-07-10', '2026-07-12', 'Reunião com cliente estratégico',          'PLANEJADA'),
    ('João Victor Bagatim',    'Rio de Janeiro - RJ',   '2026-06-20', '2026-06-23', 'Conferência de tecnologia',                'EM_ANDAMENTO'),
    ('Daniel Lima',            'Brasília - DF',         '2026-05-05', '2026-05-07', 'Apresentação de resultados trimestrais',   'CONCLUIDA');

-- Consulta para verificar se os dados foram inseridos
SELECT status, COUNT(*) AS total FROM travels GROUP BY status;
