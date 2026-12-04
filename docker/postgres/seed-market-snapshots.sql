--
-- PostgreSQL database dump
--

\restrict FUYnMawacfxMJ83xhWaEjorfb3rbbPFG1RatUf0zCGkEph2KUHMV4tDFLM2aMPN

-- Dumped from database version 18.7
-- Dumped by pg_dump version 18.7

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

--
-- Data for Name: market_snapshots; Type: TABLE DATA; Schema: public; Owner: -
--

INSERT INTO public.market_snapshots (snapshot_id, created_at, snapshot_date, source, status) VALUES (1, '2026-12-04 01:46:50.984611', '2026-12-04', 'SYNTHETIC', 'COMPLETE');
INSERT INTO public.market_snapshots (snapshot_id, created_at, snapshot_date, source, status) VALUES (2, '2026-12-04 01:52:57.619608', '2026-12-04', 'SYNTHETIC', 'COMPLETE');
INSERT INTO public.market_snapshots (snapshot_id, created_at, snapshot_date, source, status) VALUES (3, '2026-12-04 02:20:26.378342', '2026-12-04', 'SYNTHETIC', 'IN_PROGRESS');
INSERT INTO public.market_snapshots (snapshot_id, created_at, snapshot_date, source, status) VALUES (4, '2026-12-04 09:48:35.271758', '2026-12-04', 'SYNTHETIC', 'COMPLETE');
INSERT INTO public.market_snapshots (snapshot_id, created_at, snapshot_date, source, status) VALUES (5, '2026-12-04 13:20:10.111133', '2026-12-04', 'SYNTHETIC', 'COMPLETE');
INSERT INTO public.market_snapshots (snapshot_id, created_at, snapshot_date, source, status) VALUES (6, '2026-12-04 13:33:17.176674', '2026-12-04', 'SYNTHETIC', 'COMPLETE');


--
-- Name: market_snapshots_snapshot_id_seq; Type: SEQUENCE SET; Schema: public; Owner: -
--

SELECT pg_catalog.setval('public.market_snapshots_snapshot_id_seq', 6, true);


--
-- PostgreSQL database dump complete
--

\unrestrict FUYnMawacfxMJ83xhWaEjorfb3rbbPFG1RatUf0zCGkEph2KUHMV4tDFLM2aMPN
