(ns aoc-clj.year-2026.day11-test
  (:require [clojure.test :refer [deftest testing is]]
            [aoc-clj.util.interface :as u]
            [aoc-clj.year-2026.day11 :as d11]))

(def day11-input (u/parse-puzzle-input d11/parse 2026 11))

(deftest part1-test
  (testing "Reproduces the answer for day11, part1"
    (is (= :not-implemented (d11/part1 day11-input)))))

(deftest part2-test
  (testing "Reproduces the answer for day11, part2"
    (is (= :not-implemented (d11/part2 day11-input)))))
