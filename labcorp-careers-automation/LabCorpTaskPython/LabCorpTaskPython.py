from selenium import webdriver
from selenium.webdriver.chrome.service import Service
from selenium.webdriver.chrome.options import Options
from selenium.webdriver.common.by import By
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC
from webdriver_manager.chrome import ChromeDriverManager
import time

# Setup browser
options = Options()
driver = webdriver.Chrome(service=Service(ChromeDriverManager().install()), options=options)
wait = WebDriverWait(driver, 15)

try:
    # 1. Open Labcorp
    driver.get("https://www.labcorp.com")
    
    # 2. Click Careers
    careers_link = wait.until(EC.element_to_be_clickable((By.LINK_TEXT, "Careers")))
    careers_link.click()
    
    # 3. Find and click IT Jobs
    it_jobs = wait.until(EC.element_to_be_clickable((By.LINK_TEXT, "IT Jobs")))
    driver.execute_script("arguments[0].scrollIntoView();", it_jobs)
    it_jobs.click()
    
    # 4. Click Senior Software Engineer (assuming text match)
    job_link = wait.until(EC.element_to_be_clickable((By.PARTIAL_LINK_TEXT, "Senior Software Engineer")))
    driver.execute_script("arguments[0].scrollIntoView();", job_link)
    job_link.click()
    
    # 5. Capture Info
    title = driver.find_element(By.TAG_NAME, "h1").text
    location = driver.find_element(By.CLASS_NAME, "job-location").text # Adjust selector based on site DOM
    job_id = driver.find_element(By.CLASS_NAME, "job-id").text
    
    print(f"Title: {title}\nLocation: {location}\nID: {job_id}")
    
    # Capture 3 Responsibilities
    resps = driver.find_elements(By.CSS_SELECTOR, "ul.job-responsibilities li")
    for i in range(3):
        print(f"Responsibility {i+1}: {resps[i].text}")
        
    # 6. Apply Now
    apply_btn = driver.find_element(By.LINK_TEXT, "Apply Now")
    apply_btn.click()
    
    # Verify title on next page
    confirm_title = wait.until(EC.visibility_of_element_located((By.CLASS_NAME, "job-title"))).text
    print(f"Confirmation: {title == confirm_title}")
    
    # 7. Return to Home
    driver.find_element(By.LINK_TEXT, "Careers Home").click()

finally:
    time.sleep(5)
    driver.quit()